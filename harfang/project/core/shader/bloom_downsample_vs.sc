$input a_position, a_texcoord0
$output v_texcoord0

#include <forward_pipeline.sh>

uniform vec4 u_source_rect;

void main() {
	gl_Position = mul(u_viewProj, vec4(a_position.xy, 0.0, 1.0) );
	v_texcoord0 = mix(u_source_rect.xy, u_source_rect.zw, a_texcoord0.xy) / uResolution.xy; // interpolate source rect as UV over primitive
}
