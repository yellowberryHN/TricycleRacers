Function trackdelete%()
    Delete Each trackpiece
    If (track <> $00) Then
        freeentity(track)
        track = $00
    EndIf
    If (trackwall <> $00) Then
        freeentity(trackwall)
        trackwall = $00
    EndIf
    If (tracklights <> $00) Then
        freeentity(tracklights)
        tracklights = $00
    EndIf
    lightdeleteall()
    Return $00
End Function
