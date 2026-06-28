Generate and install the app icon for /tmp/bsdex-advisory-point.

Use the imagegen skill with the built-in image generation tool. The output must be filesystem-backed: after generation, copy or move the selected PNG from $CODEX_HOME/generated_images/... into:
/tmp/bsdex-advisory-point/app/src/main/res/drawable/icon.png

Do not use ImageMagick, convert, SVG rasterization, gradients, text labels, launcher/mipmap assets, or hand-drawn placeholder artwork.
Do not push to GitHub, do not update Asana, and do not send Slack.

App name: Bsdex Advisory Point
Type: service
Primary color: #1565C0

Required icon quality:
- PNG file at least 5 KB.
- Flat/vector-style logo on a pure white background.
- Has thematic graphic elements beyond only letters.
- Not photorealistic and not a 3D render.
- If letters are present, all characters are sharp, uniform, and fully legible.
- Centered composition with complete, uncropped shapes.

Use this prompt content:
```text
professional vector logo, bold #1565C0 lettering "BAP" combined with gear, shield, clipboard, calendar accent integrated into the design, white background, perfectly centered composition, all shapes complete and uncut, clean flat vector illustration, sharp and fully legible typography, commercial logo quality

Negative prompt:
gradient background, colored background, dark background, photo realistic, photograph, realistic rendering, 3D render, garbled text, illegible letters, deformed letterforms, letters only on plain background, monogram without graphics, off-center, cropped elements, incomplete shapes, blurry, low quality, pixelated, watermark, sketch, rough edges, drop shadow

```



After saving icon.png, validate it with `file --mime-type -b` and `stat -c%s`.
