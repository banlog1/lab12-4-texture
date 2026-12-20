#version 460 core
in vec2 TexCoord;
out vec4 FragColor;
uniform sampler2D ourTexture;
uniform vec3 globalAmbientLight;

void main() {
    vec4 texColor = texture(ourTexture, TexCoord);
    FragColor = vec4(texColor.rgb * globalAmbientLight, texColor.a);
}
