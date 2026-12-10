Function editorupdateimages%()
    Local local0.alphagadget
    Local local1%
    local0 = alphagadget("trackgroundimage")
    If (tracktexture <> $00) Then
        local1 = getbrushtexture(tracktexture, $00)
        If (local1 <> $00) Then
            entitytexture(local0\Field17[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagadget("trackwallimage")
    If (trackwalltexture <> $00) Then
        local1 = getbrushtexture(trackwalltexture, $00)
        If (local1 <> $00) Then
            entitytexture(local0\Field17[$00], local1, $00, $00)
        EndIf
    EndIf
    local0 = alphagadget("tracklightsimage")
    If (tracklighttype = $FFFFFFFF) Then
        entityblend(local0\Field17[$00], $00)
    Else
        If (editortracklighttexture <> $00) Then
            freetexture(editortracklighttexture)
            editortracklighttexture = $00
        EndIf
        editortracklighttexture = loadtexture((("Gfx\light" + (Str tracklighttype)) + ".png"), $01)
        If (editortracklighttexture <> $00) Then
            entitytexture(local0\Field17[$00], editortracklighttexture, $00, $00)
            entityblend(local0\Field17[$00], $01)
        EndIf
    EndIf
    Return $00
End Function
