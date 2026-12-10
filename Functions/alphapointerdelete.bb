Function alphapointerdelete%()
    If (alphamousepointer <> $00) Then
        freeentity(alphamousepointer)
        alphamousepointer = $00
    EndIf
    If (alphamousepointertexture <> $00) Then
        freetexture(alphamousepointertexture)
        alphamousepointertexture = $00
    EndIf
    Return $00
End Function
