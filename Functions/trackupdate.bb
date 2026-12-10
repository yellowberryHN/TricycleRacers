Function trackupdate%()
    Local local0.bezier
    Local local1%
    Local local2%
    trackdelete()
    tracknew(trackbrush, trackbrushwall, trackwidth, trackheight, tracksec, tracklighttype, tracklightsec)
    entitypickmode(track, $02, $01)
    entitypickmode(worldterrain, $02, $01)
    For local0 = Each bezier
        For local1 = $00 To $03 Step $01
            If (local0\Field3[local1] <> $00) Then
                local2 = linepick(local0\Field0[local1], 400.0, local0\Field2[local1], 0.0, -600.0, 0.0, 0.0)
                If (local2 <> $00) Then
                    local0\Field1[local1] = pickedy()
                    bezierupdate(local0, local0)
                EndIf
            EndIf
        Next
    Next
    entitypickmode(track, $00, $01)
    Return $00
End Function
