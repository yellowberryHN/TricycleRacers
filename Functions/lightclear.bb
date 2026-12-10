Function lightclear%()
    Local local0%
    For local0 = $00 To $05 Step $01
        If (lightdirectx(local0) <> $00) Then
            freeentity(lightdirectx(local0))
            lightdirectx(local0) = $00
        EndIf
    Next
    Return $00
End Function
