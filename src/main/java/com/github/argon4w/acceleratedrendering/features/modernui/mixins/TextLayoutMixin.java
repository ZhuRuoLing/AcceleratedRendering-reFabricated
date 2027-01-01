package com.github.argon4w.acceleratedrendering.features.modernui.mixins;

import com.github.argon4w.acceleratedrendering.core.CoreFeature;
import com.github.argon4w.acceleratedrendering.core.buffers.accelerated.builders.VertexConsumerExtension;
import com.github.argon4w.acceleratedrendering.core.utils.DoNothingVertexConsumer;
import com.github.argon4w.acceleratedrendering.features.modernui.renderers.AcceleratedMUIBgRenderer;
import com.github.argon4w.acceleratedrendering.features.modernui.renderers.AcceleratedMUIGlyphRenderer;
import com.github.argon4w.acceleratedrendering.features.modernui.renderers.AcceleratedMUIOutlineRenderer;
import com.github.argon4w.acceleratedrendering.features.mods.ModsFeature;
import com.github.argon4w.acceleratedrendering.features.text.AcceleratedTextRenderingFeature;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import com.mojang.blaze3d.vertex.VertexConsumer;
import icyllis.modernui.mc.text.GLBakedGlyph;
import icyllis.modernui.mc.text.TextLayout;
import lombok.experimental.ExtensionMethod;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.FastColor;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@ExtensionMethod(VertexConsumerExtension.class)
@Mixin			(TextLayout				.class)
public class TextLayoutMixin {

	@Shadow @Final private float mTotalAdvance;

	@Unique private static final Matrix3f NORMAL = new Matrix3f().identity();

	@WrapOperation(
			method	= "drawText",
			at		= {
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 1
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 2
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 3
					)
			}
	)
	public VertexConsumer preventVanillaGlyphVertex(
			VertexConsumer						instance,
			Matrix4f							pose,
			float								positionX,
			float								positionY,
			float								positionZ,
			Operation<VertexConsumer>			original,
			@Share("skipGlyph") LocalBooleanRef	skipGlyph
	) {
		return skipGlyph.get() ? DoNothingVertexConsumer.INSTANCE : original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}

	@WrapOperation(
			method	= "drawText",
			at		= {
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 5
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 6
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 7
					)
			}
	)
	public VertexConsumer preventVanillaBgVertex(
			VertexConsumer						instance,
			Matrix4f							pose,
			float								positionX,
			float								positionY,
			float								positionZ,
			Operation<VertexConsumer>			original,
			@Share("skipBg") LocalBooleanRef	skipBg
	) {
		return skipBg.get() ? DoNothingVertexConsumer.INSTANCE : original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}

	@WrapOperation(
			method	= "drawTextOutline",
			at		= {
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 1
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 2
					),
					@At(
							value	= "INVOKE",
							target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
							ordinal	= 3
					)
			}
	)
	public VertexConsumer preventVanillaOutlineVertex(
			VertexConsumer							instance,
			Matrix4f								pose,
			float									positionX,
			float									positionY,
			float									positionZ,
			Operation<VertexConsumer>				original,
			@Share("skipOutline") LocalBooleanRef	skipOutline
	) {
		return skipOutline.get() ? DoNothingVertexConsumer.INSTANCE : original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}

	@WrapOperation(
			method	= "drawText",
			at		= @At(
					value	= "INVOKE",
					target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
					ordinal	= 0
			)
	)
	public VertexConsumer drawMUIGlyph(
			VertexConsumer									instance,
			Matrix4f										pose,
			float											positionX,
			float											positionY,
			float											positionZ,
			Operation<VertexConsumer>						original,
			@Share("skipGlyph")				LocalBooleanRef	skipGlyph,
			@Local(index = 33)				GLBakedGlyph	glyph,
			@Local(index = 35)				float			glyphX,
			@Local(index = 36)				float			glyphY,
			@Local(index = 37)				float			width,
			@Local(index = 38)				float			height,
			@Local(index = 46)				float			upSkew,
			@Local(index = 47)				float			downSkew,
			@Local(index = 5)				int				red,
			@Local(index = 6)				int				green,
			@Local(index = 7)				int				blue,
			@Local(index = 8)				int				alpha,
			@Local(index = 14)				int				packedLight
	) {
		var extension = instance.getAccelerated();

		if (			CoreFeature						.isLoaded						()
				&&		AcceleratedTextRenderingFeature	.isEnabled						()
				&&		AcceleratedTextRenderingFeature	.shouldUseAcceleratedPipeline	()
				&&		ModsFeature						.isEnabled						()
				&&		ModsFeature						.shouldAccelerateModernUI		()
				&&	(	CoreFeature						.isRenderingLevel				()
				||		CoreFeature						.isRenderingGui					())
				&&		extension						.isAccelerated					()
		) {
			skipGlyph.set(true);

			extension.doRender(
					AcceleratedMUIGlyphRenderer.INSTANCE,
					AcceleratedMUIGlyphRenderer.context(
							glyph,
							glyphX,
							glyphY,
							width,
							height,
							upSkew,
							downSkew
					),
					pose,
					NORMAL,
					packedLight,
					OverlayTexture.NO_OVERLAY,
					FastColor.ARGB32.color(
							alpha,
							red,
							green,
							blue
					)
			);

			return DoNothingVertexConsumer.INSTANCE;
		}

		return original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}

	@WrapOperation(
			method	= "drawText",
			at		= @At(
					value	= "INVOKE",
					target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
					ordinal	= 4
			)
	)
	public VertexConsumer drawMUIBg(
			VertexConsumer									instance,
			Matrix4f										pose,
			float											positionX,
			float											positionY,
			float											positionZ,
			Operation<VertexConsumer>						original,
			@Share("skipBg")				LocalBooleanRef	skipBg,
			@Local(index = 3)				float			backgroundX,
			@Local(index = 4)				float			backgroundTop,
			@Local(index = 13)				int				backgroundColor,
			@Local(index = 14)				int				packedLight
	) {
		var extension = instance.getAccelerated();

		if (			CoreFeature						.isLoaded						()
				&&		AcceleratedTextRenderingFeature	.isEnabled						()
				&&		AcceleratedTextRenderingFeature	.shouldUseAcceleratedPipeline	()
				&&		ModsFeature						.isEnabled						()
				&&		ModsFeature						.shouldAccelerateModernUI		()
				&&	(	CoreFeature						.isRenderingLevel				()
				||		CoreFeature						.isRenderingGui					())
				&&		extension						.isAccelerated					()
		) {
			skipBg.set(true);

			extension.doRender(
					AcceleratedMUIBgRenderer.INSTANCE,
					AcceleratedMUIBgRenderer.context(
							backgroundX,
							backgroundTop,
							mTotalAdvance
					),
					pose,
					NORMAL,
					packedLight,
					OverlayTexture.NO_OVERLAY,
					backgroundColor
			);

			return DoNothingVertexConsumer.INSTANCE;
		}

		return original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}

	@WrapOperation(
			method	= "drawTextOutline",
			at		= @At(
					value	= "INVOKE",
					target	= "Lcom/mojang/blaze3d/vertex/VertexConsumer;addVertex(Lorg/joml/Matrix4f;FFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
					ordinal	= 0
			)
	)
	public VertexConsumer drawMUIOutline(
			VertexConsumer									instance,
			Matrix4f										pose,
			float											positionX,
			float											positionY,
			float											positionZ,
			Operation<VertexConsumer>						original,
			@Share("skipOutline") 			LocalBooleanRef	skipOutline,
			@Local(index = 21)				GLBakedGlyph	glyph,
			@Local(index = 23)				float			glyphX,
			@Local(index = 24)				float			glyphY,
			@Local(index = 25)				float			width,
			@Local(index = 26)				float			height,
			@Local(index = 18)				float			sBloat,
			@Local(index = 5)				int				red,
			@Local(index = 6)				int				green,
			@Local(index = 7)				int				blue,
			@Local(index = 8)				int				alpha,
			@Local(index = 9)				int				packedLight
	) {
		var extension = instance.getAccelerated();

		if (			CoreFeature						.isLoaded						()
				&&		AcceleratedTextRenderingFeature	.isEnabled						()
				&&		AcceleratedTextRenderingFeature	.shouldUseAcceleratedPipeline	()
				&&		ModsFeature						.isEnabled						()
				&&		ModsFeature						.shouldAccelerateModernUI		()
				&&	(	CoreFeature						.isRenderingLevel				()
				||		CoreFeature						.isRenderingGui					())
				&&		extension						.isAccelerated					()
		) {
			skipOutline.set(true);

			extension.doRender(
					AcceleratedMUIOutlineRenderer.INSTANCE,
					AcceleratedMUIOutlineRenderer.context(
							glyph,
							glyphX,
							glyphY,
							width,
							height,
							sBloat
					),
					pose,
					NORMAL,
					packedLight,
					OverlayTexture.NO_OVERLAY,
					FastColor.ARGB32.color(
							alpha,
							red,
							green,
							blue
					)
			);

			return DoNothingVertexConsumer.INSTANCE;
		}

		return original.call(
				instance,
				pose,
				positionX,
				positionY,
				positionZ
		);
	}
}
