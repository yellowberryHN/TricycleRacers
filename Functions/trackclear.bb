Function trackclear%()
    Local local0%
    If (tracktexture <> $00) Then
        freebrush(tracktexture)
        tracktexture = $00
    EndIf
    If (trackwalltexture <> $00) Then
        freebrush(trackwalltexture)
        trackwalltexture = $00
    EndIf
    If (trackfinishflag <> $00) Then
        freebrush(trackfinishflag)
        trackfinishflag = $00
    EndIf
    For local0 = $00 To $03 Step $01
        If (tracklight(local0) <> $00) Then
            freeentity(tracklight(local0))
            tracklight(local0) = $00
        EndIf
        If (tracklighttexture(local0) <> $00) Then
            freetexture(tracklighttexture(local0))
            tracklighttexture(local0) = $00
        EndIf
    Next
    trackdelete()
    bezierdeleteall()
    Return $00
End Function
