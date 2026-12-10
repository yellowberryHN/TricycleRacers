Function trackinit%()
    Local local0%
    Local local1#
    Local local2%
    trackloadtextures()
    trackfinishflag = loadbrush("Gfx\finishflag0.png", $01, 1.0, 1.0)
    Restore DATA_000002B0
    For local0 = $00 To $03 Step $01
        tracklight(local0) = loadmesh((("Models\Light" + (Str local0)) + ".3ds"), $00)
        rotatemesh(tracklight(local0), -90.0, 90.0, 0.0)
        local1 = 3.0
        scalemesh(tracklight(local0), local1, local1, local1)
        tracklighttexture(local0) = loadtexture((("Gfx\lighttexture" + (Str local0)) + ".png"), $41)
        hideentity(tracklight(local0))
        For local2 = $00 To $03 Step $01
            Read tracklightpos(local0, local2)
            If (local2 < $03) Then
                tracklightpos(local0, local2) = (tracklightpos(local0, local2) * local1)
            EndIf
        Next
    Next
    Delete Each trackpiece
    Delete Each light
    Delete Each lightdirectx
    Return $00
End Function
