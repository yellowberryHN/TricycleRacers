Function worldmaketrans%(arg0#)
    entityalpha(worldsky, arg0)
    entityalpha(worldwaterplane, arg0)
    entityalpha(worldgroundplane, arg0)
    entityalpha(worldterrain, arg0)
    If (track <> $00) Then
        entityalpha(track, arg0)
    EndIf
    If (trackcopy <> $00) Then
        entityalpha(trackcopy, arg0)
    EndIf
    If (trackwall <> $00) Then
        entityalpha(trackwall, arg0)
    EndIf
    If (trackwallcopy <> $00) Then
        entityalpha(trackwallcopy, arg0)
    EndIf
    If (tracklights <> $00) Then
        entityalpha(tracklights, arg0)
    EndIf
    Return $00
End Function
