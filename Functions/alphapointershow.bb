Function alphapointershow%()
    alphamousepointerhide = $00
    If (alphamousepointer <> $00) Then
        showentity(alphamousepointer)
    EndIf
    Return $00
End Function
