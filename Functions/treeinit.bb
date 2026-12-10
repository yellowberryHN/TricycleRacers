Function treeinit%()
    Local local0%
    For local0 = $00 To $0A Step $01
        treetexture(local0) = loadtexture((("Gfx\Bark" + (Str local0)) + ".png"), $39)
        treeleaftexture(local0) = loadtexture((("Gfx\Leaf" + (Str local0)) + ".png"), $3D)
    Next
    Return $00
End Function
