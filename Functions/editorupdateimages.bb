Function editorupdateimages%()
    Local local0.alphagadget
    Local local1%
    local0 = alphagethandle("trackgroundimage")
    If (tracktexture <> $00) Then
        local1 = GetBrushTexture(tracktexture, $00)
        If (local1 <> $00) Then
            EntityTexture(local0\e[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagethandle("trackwallimage")
    If (trackwalltexture <> $00) Then
        local1 = GetBrushTexture(trackwalltexture, $00)
        If (local1 <> $00) Then
            EntityTexture(local0\e[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagethandle("tracklightsimage")
    If (tracklighttype = $FFFFFFFF) Then
        EntityBlend(local0\e[$00], $00)
    Else
        If (editortracklighttexture <> $00) Then
            FreeTexture(editortracklighttexture)
            editortracklighttexture = $00
        EndIf
        editortracklighttexture = LoadTexture((("Gfx\light" + (Str tracklighttype)) + ".png"), $01)
        If (editortracklighttexture <> $00) Then
            EntityTexture(local0\e[$00], editortracklighttexture, $00, $00)
            EntityBlend(local0\e[$00], $01)
        EndIf
    EndIf
    Return $00
End Function