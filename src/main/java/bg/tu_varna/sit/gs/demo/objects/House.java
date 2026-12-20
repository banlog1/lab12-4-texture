package bg.tu_varna.sit.gs.demo.objects;

import bg.tu_varna.sit.gs.demo.Danni;
import bg.tu_varna.sit.gs.demo.assets.LGeometry;
import bg.tu_varna.sit.gs.material.Texture;
import bg.tu_varna.sit.gs.mesh.DrawMode;
import bg.tu_varna.sit.gs.mesh.Mesh;
import bg.tu_varna.sit.gs.model.TexturedModelElement;
import bg.tu_varna.sit.gs.scene.SceneObject;

public class House extends SceneObject {

        public House() {
            buildHouse();
        }

        private void buildHouse() {
            Mesh mesh = new Mesh(DrawMode.TRIANGLES, new LGeometry());
            Texture tex = new Texture("textures/" + Danni.TEXTURE);
            getModel().addElement(new TexturedModelElement(mesh, tex));
        }

        @Override
        public void update() {
        }
    }