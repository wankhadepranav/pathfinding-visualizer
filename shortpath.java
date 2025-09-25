import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Collections;


public class shortpath extends JFrame {

    private final GridPanel gridPanel;
    private final JLabel statusLabel;
    private final JSlider speedSlider;

    private enum DrawMode {
        SET_START, SET_END, DRAW_WALL, ERASE
    }

    private DrawMode currentMode = DrawMode.DRAW_WALL; 

    /**
     * Main class constructor. Sets up the main window and UI components.
     */
    public shortpath() {
        super("Dijkstra's Pathfinding Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        gridPanel = new GridPanel(50, 35); 
        statusLabel = new JLabel("Click 'Set Start', 'Set End', or 'Draw Wall' then interact with the grid. Click 'Start' to visualize.", SwingConstants.CENTER);

        
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        JButton setStartButton = new JButton("Set Start");
        setStartButton.addActionListener(e -> {
            currentMode = DrawMode.SET_START;
            statusLabel.setText("Click on a cell to set the START point.");
        });

        JButton setEndButton = new JButton("Set End");
        setEndButton.addActionListener(e -> {
            currentMode = DrawMode.SET_END;
            statusLabel.setText("Click on a cell to set the END point.");
        });

        JButton drawWallButton = new JButton("Draw Wall");
        drawWallButton.addActionListener(e -> {
            currentMode = DrawMode.DRAW_WALL;
            statusLabel.setText("Click and drag to draw walls.");
        });

        JButton eraseButton = new JButton("Erase");
        eraseButton.addActionListener(e -> {
            currentMode = DrawMode.ERASE;
            statusLabel.setText("Click and drag to erase walls, start, or end points.");
        });

        JButton startButton = new JButton("Start");
        startButton.addActionListener(e -> {
            statusLabel.setText("Visualizing...");
            gridPanel.startVisualization();
        });
        
        JButton stopButton = new JButton("Stop");
        stopButton.addActionListener(e -> {
             statusLabel.setText("Visualization stopped.");
             gridPanel.stopVisualization();
        });

        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> {
            gridPanel.resetGrid();
            statusLabel.setText("Grid cleared. Set start and end points.");
        });
        
        speedSlider = new JSlider(0, 50, 10); 
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        buttonPanel.add(setStartButton);
        buttonPanel.add(setEndButton);
        buttonPanel.add(drawWallButton);
        buttonPanel.add(eraseButton);
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(resetButton);

        JPanel sliderPanel = new JPanel();
        sliderPanel.add(new JLabel("Speed (Fast"));
        sliderPanel.add(speedSlider);
        sliderPanel.add(new JLabel("Slow)"));

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(sliderPanel, BorderLayout.SOUTH);

        add(gridPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        add(statusLabel, BorderLayout.NORTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Represents a single cell in the grid.
     */
    private static class Cell {
        final int row, col;
        int distance = Integer.MAX_VALUE;
        boolean isWall = false;
        Cell predecessor = null;

        // For visualization
        boolean isVisited = false;
        boolean isPath = false;

        Cell(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void reset() {
            distance = Integer.MAX_VALUE;
            predecessor = null;
            isVisited = false;
            isPath = false;
        }
    }

    /**
     * The main panel for drawing the grid and handling user interactions.
     */
    private class GridPanel extends JPanel {
        private final int gridCols;
        private final int gridRows;
        private final int cellSize = 20; 

        private final Cell[][] grid;
        private Cell startNode = null;
        private Cell endNode = null;
        
        private Timer animationTimer; 
        private PriorityQueue<Cell> pq;

        public GridPanel(int cols, int rows) {
            this.gridCols = cols;
            this.gridRows = rows;
            this.grid = new Cell[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    grid[r][c] = new Cell(r, c);
                }
            }
            setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));
            setBackground(Color.WHITE);
            
            setupMouseListeners();
        }

        private void setupMouseListeners() {
            MouseAdapter mouseAdapter = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    handleGridInteraction(e);
                }
                @Override
                public void mouseDragged(MouseEvent e) {
                    handleGridInteraction(e);
                }
            };
            addMouseListener(mouseAdapter);
            addMouseMotionListener(mouseAdapter);
        }

        private void handleGridInteraction(MouseEvent e) {
            int col = e.getX() / cellSize;
            int row = e.getY() / cellSize;

            if (row < 0 || row >= gridRows || col < 0 || col >= gridCols) return;
            
            if (animationTimer != null && animationTimer.isRunning()) return; 
            
            Cell cell = grid[row][col];
            
            switch (currentMode) {
                case SET_START:
                    if (startNode != null) startNode.isWall = false; 
                    startNode = cell;
                    break;
                case SET_END:
                    if (endNode != null) endNode.isWall = false; 
                    endNode = cell;
                    break;
                case DRAW_WALL:
                    if (cell != startNode && cell != endNode) {
                        cell.isWall = true;
                    }
                    break;
                case ERASE:
                    if (cell == startNode) startNode = null;
                    if (cell == endNode) endNode = null;
                    cell.isWall = false;
                    break;
            }
            repaint();
        }

        public void startVisualization() {
            if (startNode == null || endNode == null) {
                statusLabel.setText("Please set both a start and an end point before starting.");
                return;
            }
             if (animationTimer != null && animationTimer.isRunning()) {
                return;
            }
            
          
            for (int r = 0; r < gridRows; r++) {
                for (int c = 0; c < gridCols; c++) {
                    grid[r][c].reset();
                }
            }

            pq = new PriorityQueue<>(Comparator.comparingInt(c -> c.distance));
            startNode.distance = 0;
            pq.add(startNode);
            
            int delay = speedSlider.getValue();
            if (delay == 0) {
                runInstantly();
            } else {
                animationTimer = new Timer(delay, e -> animationStep());
                animationTimer.start();
            }
        }

        private void runInstantly() {
             boolean pathFound = false;
             while (!pq.isEmpty()) {
                Cell current = pq.poll();
                current.isVisited = true;
                if (current == endNode) {
                    pathFound = true;
                    break; 
                }
                exploreNeighbors(current);
            }
            if (pathFound) {
                statusLabel.setText("Path found! Total distance: " + endNode.distance);
                drawFinalPath();
            } else {
                statusLabel.setText("No path found.");
            }
            repaint();
        }
        
        private void animationStep() {
            if (pq.isEmpty()) {
                animationTimer.stop();
                statusLabel.setText("No path found.");
                return;
            }

            Cell current = pq.poll();
            current.isVisited = true;
            
            if (current == endNode) {
                animationTimer.stop();
                statusLabel.setText("Path found! Total distance: " + endNode.distance);
                drawFinalPath();
                return;
            }
            
            exploreNeighbors(current);
            repaint();
        }

        private void exploreNeighbors(Cell current) {
            int[] dr = {-1, 1, 0, 0}; 
            int[] dc = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int nextRow = current.row + dr[i];
                int nextCol = current.col + dc[i];
                
                if (nextRow >= 0 && nextRow < gridRows && nextCol >= 0 && nextCol < gridCols) {
                    Cell neighbor = grid[nextRow][nextCol];
                    if (!neighbor.isWall && !neighbor.isVisited) {
                        int newDist = current.distance + 1; 
                        if (newDist < neighbor.distance) {
                            neighbor.distance = newDist;
                            neighbor.predecessor = current;
                            pq.add(neighbor);
                        }
                    }
                }
            }
        }
        
        public void stopVisualization() {
            if (animationTimer != null) {
                animationTimer.stop();
            }
        }
        
        private void drawFinalPath() {
            Cell current = endNode;
            while(current != null) {
                current.isPath = true;
                current = current.predecessor;
            }
            repaint();
        }

        public void resetGrid() {
            stopVisualization();
            startNode = null;
            endNode = null;
            for (int r = 0; r < gridRows; r++) {
                for (int c = 0; c < gridCols; c++) {
                    grid[r][c].isWall = false;
                    grid[r][c].reset();
                }
            }
            repaint();
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int r = 0; r < gridRows; r++) {
                for (int c = 0; c < gridCols; c++) {
                    Cell cell = grid[r][c];
                    // --- Set cell color based on its state ---
                    if (cell == startNode) {
                        g.setColor(Color.GREEN);
                    } else if (cell == endNode) {
                        g.setColor(Color.RED);
                    } else if (cell.isPath) {
                        g.setColor(Color.YELLOW);
                    } else if (cell.isVisited) {
                        g.setColor(new Color(173, 216, 230)); 
                    } else if (cell.isWall) {
                        g.setColor(Color.DARK_GRAY);
                    } else {
                        g.setColor(Color.WHITE);
                    }

                    g.fillRect(c * cellSize, r * cellSize, cellSize, cellSize);
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawRect(c * cellSize, r * cellSize, cellSize, cellSize);
                }
            }
        }
    }

    /**
     * The main entry point for the application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(shortpath::new);
    }
}

