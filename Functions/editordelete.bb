Function editordelete%()
    loadingscreen()
    If (editorcamera <> $00) Then
        freeentity(editorcamera)
        editorcamera = $00
    EndIf
    If (editorcamerapivot <> $00) Then
        freeentity(editorcamerapivot)
        editorcamerapivot = $00
    EndIf
    If (editorskytexture <> $00) Then
        freetexture(editorskytexture)
        editorskytexture = $00
    EndIf
    If (editorgroundtexture <> $00) Then
        freetexture(editorgroundtexture)
        editorgroundtexture = $00
    EndIf
    If (editorground <> $00) Then
        freeentity(editorground)
        editorground = $00
    EndIf
    If (editorgroundbrush <> $00) Then
        freebrush(editorgroundbrush)
        editorgroundbrush = $00
    EndIf
    worlddelete()
    powerupdeleteall()
    powerupclear()
    trackclear()
    objectdeleteall()
    objectclear()
    alphaclear()
    lightdeleteall()
    lightclear()
    emittersystemclear()
    Return $00
End Function
