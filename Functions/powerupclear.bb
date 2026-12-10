Function powerupclear%()
    Local local0%
    For local0 = $00 To $14 Step $01
        If (poweruptemplate(local0) <> $00) Then
            freeentity(poweruptemplate(local0))
            poweruptemplate(local0) = $00
        EndIf
        If (poweruptexture(local0) <> $00) Then
            freetexture(poweruptexture(local0))
            poweruptexture(local0) = $00
        EndIf
        If (poweruptexturegui(local0) <> $00) Then
            freetexture(poweruptexturegui(local0))
            poweruptexturegui(local0) = $00
        EndIf
    Next
    If (powerupselectcube <> $00) Then
        freeentity(powerupselectcube)
        powerupselectcube = $00
    EndIf
    Return $00
End Function
