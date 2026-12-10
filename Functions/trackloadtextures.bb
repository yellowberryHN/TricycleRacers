Function trackloadtextures%()
    If (tracktexture <> $00) Then
        freebrush(tracktexture)
        tracktexture = $00
    EndIf
    If (trackwalltexture <> $00) Then
        freebrush(trackwalltexture)
        trackwalltexture = $00
    EndIf
    tracktexture = loadbrush((("Gfx\track" + (Str trackbrush)) + ".png"), $09, 1.0, 1.0)
    trackwalltexture = loadbrush((("Gfx\wall" + (Str trackbrushwall)) + ".png"), $2D, 1.0, 1.0)
    Return $00
End Function
