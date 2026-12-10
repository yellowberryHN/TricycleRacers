Function fadedelete%()
    If (fadeentity <> $00) Then
        freeentity(fadeentity)
        fadeentity = $00
    EndIf
    If (fadecamera <> $00) Then
        freeentity(fadecamera)
        fadecamera = $00
    EndIf
    Return $00
End Function
