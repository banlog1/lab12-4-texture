package bg.tu_varna.sit.gs.demo.assets;

import bg.tu_varna.sit.gs.demo.Danni;
import bg.tu_varna.sit.gs.mesh.Geometry;
import bg.tu_varna.sit.gs.mesh.VertexAttribute;

public class LGeometry extends Geometry {
    public LGeometry() {
        setData(createVertices());
        setAttributes(new VertexAttribute[]{
                new VertexAttribute(0, 3),  // x, y, z
                new VertexAttribute(1, 2)   // u, v
        });
        setStride(5 * Float.BYTES);
    }

    private float[] createVertices() {
        // Контур на буквата L, обхождан обратно на часовниковата стрелка.
        float[] A = {Danni.LEFT,    Danni.BOTTOM};
        float[] B = {Danni.RIGHT,   Danni.BOTTOM};
        float[] C = {Danni.RIGHT,   Danni.INNER_Y};
        float[] D = {Danni.INNER_X, Danni.INNER_Y};
        float[] E = {Danni.INNER_X, Danni.TOP};
        float[] F = {Danni.LEFT,    Danni.TOP};
        float[][] points = {A,B,C,  A,C,D,  A,D,E,  A,E,F};
        float xMin = A[0], xMax = B[0], yMin = A[1], yMax = F[1];

        float[] data = new float[points.length * 5];
        int i = 0;
        for (float[] p : points) {
            data[i++] = p[0];
            data[i++] = p[1];
            data[i++] = 0f;
            // Един общ диапазон за цялата фигура. Повторението е в шейдъра.
            data[i++] = (p[0] - xMin) / (xMax - xMin);
            data[i++] = (p[1] - yMin) / (yMax - yMin);
        }
        return data;
    }
}
