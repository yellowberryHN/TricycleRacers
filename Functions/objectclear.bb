Function objectclear%()
    Local local0%
    For local0 = $00 To maxobjects Step $01
        If (objecttexture(local0) <> $00) Then
            freetexture(objecttexture(local0))
            objecttexture(local0) = $00
        EndIf
        If (objectmesh(local0) <> $00) Then
            freeentity(objectmesh(local0))
            objectmesh(local0) = $00
        EndIf
        If (obj(local0) <> $00) Then
            freeentity(obj(local0))
            obj(local0) = $00
        EndIf
        If (objectpreview(local0) <> $00) Then
            freetexture(objectpreview(local0))
            objectpreview(local0) = $00
        EndIf
    Next
    If (objshadowtexture <> $00) Then
        freetexture(objshadowtexture)
        objshadowtexture = $00
    EndIf
    If (objshadow <> $00) Then
        freeentity(objshadow)
        objshadow = $00
    EndIf
    If (objselectcube <> $00) Then
        freeentity(objselectcube)
        objselectcube = $00
    EndIf
    Delete Each obj
    treeclear()
    Return $00
End Function
