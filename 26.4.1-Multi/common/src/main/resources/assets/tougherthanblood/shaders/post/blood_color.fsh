#version 330
#extension GL_ARB_separate_shader_objects : require

uniform sampler2D InSampler;

layout(location = 0) in vec2 texCoord;

layout(std140) uniform ColorConfig {
    vec3 ColorScale;
    float Saturation;
};

layout(location = 0) out vec4 fragColor;

void main() {
    vec3 color = texture(InSampler, texCoord).rgb * ColorScale;
    float gray = dot(color, vec3(0.3, 0.59, 0.11));
    fragColor = vec4(mix(vec3(gray), color, Saturation), 1.0);
}
