import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.imageio.ImageIO;

    public class TreeDrawer {

        private static final int DIAMETER = 42;
        private static final int NODE_SPACING = 46;
        private static final int LEVEL_SPACING = 60;
        private static final int MARGIN = 32;

        public static void drawBST(BST tree, File output) throws IOException {
            Node root = tree.getRoot();
            int nodeCount = countNodes(root);
            int depth = treeDepth(root);

            int width = Math.max(300, nodeCount * NODE_SPACING + MARGIN * 2);
            int height = Math.max(180, depth * LEVEL_SPACING + MARGIN * 2);

            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            try {
                graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                graphics.setColor(Color.WHITE);
                graphics.fillRect(0, 0, width, height);
                graphics.setStroke(new BasicStroke(2));

                Map<Node, int[]> positions = new IdentityHashMap<>();
                int[] nextX = {0};

                assignPositions(root, 0, nextX, positions);
                drawEdges(root, positions, graphics);
                drawNodes(root, positions, graphics);
            } finally {
                graphics.dispose();
            }

            saveImage(image, output);
        }

        private static int countNodes(Node node) {
            if (node == null) {
                return 0;
            }
            return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
        }

        private static int treeDepth(Node node) {
            if (node == null) {
                return 0;
            }
            return 1 + Math.max(treeDepth(node.getLeft()), treeDepth(node.getRight()));
        }

        // Pozycje X wyznaczane w kolejności in-order gwarantują, że węzły BST nigdy na siebie nie najdą
        private static void assignPositions(
                Node node, int level, int[] nextX, Map<Node, int[]> positions
        ) {
            if (node == null) {
                return;
            }
            assignPositions(node.getLeft(), level + 1, nextX, positions);

            int x = MARGIN + nextX[0] * NODE_SPACING + NODE_SPACING / 2;
            int y = MARGIN + level * LEVEL_SPACING + LEVEL_SPACING / 2;
            positions.put(node, new int[]{x, y});
            nextX[0]++;

            assignPositions(node.getRight(), level + 1, nextX, positions);
        }

        private static void drawEdges(
                Node node, Map<Node, int[]> positions, Graphics2D graphics
        ) {
            if (node == null) {
                return;
            }
            int[] parent = positions.get(node);
            graphics.setColor(new Color(90, 100, 115));

            if (node.getLeft() != null) {
                int[] leftPos = positions.get(node.getLeft());
                graphics.drawLine(parent[0], parent[1], leftPos[0], leftPos[1]);
            }
            if (node.getRight() != null) {
                int[] rightPos = positions.get(node.getRight());
                graphics.drawLine(parent[0], parent[1], rightPos[0], rightPos[1]);
            }

            drawEdges(node.getLeft(), positions, graphics);
            drawEdges(node.getRight(), positions, graphics);
        }

        private static void drawNodes(
                Node node, Map<Node, int[]> positions, Graphics2D graphics
        ) {
            if (node == null) {
                return;
            }
            drawValue(node.getKey(), positions.get(node), graphics);
            drawNodes(node.getLeft(), positions, graphics);
            drawNodes(node.getRight(), positions, graphics);
        }

        private static void drawValue(int value, int[] position, Graphics2D graphics) {
            graphics.setColor(new Color(65, 125, 210));
            graphics.fillOval(position[0] - DIAMETER / 2, position[1] - DIAMETER / 2, DIAMETER, DIAMETER);

            graphics.setColor(Color.WHITE);
            graphics.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
            String text = Integer.toString(value);
            int textWidth = graphics.getFontMetrics().stringWidth(text);
            graphics.drawString(text, position[0] - textWidth / 2, position[1] + 5);
        }

        private static void saveImage(BufferedImage image, File output) throws IOException {
            if (!ImageIO.write(image, "png", output)) {
                throw new IOException("Nie udalo sie zapisac obrazu PNG.");
            }
            System.out.println("Zapisano wizualizacje drzewa: " + output.getAbsolutePath());
        }
    }

