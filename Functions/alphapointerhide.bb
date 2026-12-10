Function alphapointerhide%()
    alphamousepointerhide = $01
    If (alphamousepointer <> $00) Then
        hideentity(alphamousepointer)
    EndIf
    Return $00
End Function
