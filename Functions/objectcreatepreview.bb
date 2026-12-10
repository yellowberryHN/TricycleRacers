Function objectcreatepreview%(arg0%)
    Local local0%
    Local local1#
    Local local2#
    Local local3#
    Local local4%
    Local local5.treecluster
    Local local6.tree
    local0 = createtexture($40, $40, $00, $01)
    local1 = -10000.0
    local2 = -10000.0
    local3 = -10000.0
    local4 = createcamera($00)
    cameraviewport(local4, $00, $00, $40, $40)
    cameraclscolor(local4, 180.0, 180.0, 180.0)
    If (obj(arg0) = $00) Then
        If (arg0 <= $04) Then
            local5 = treecluster(arg0, local1, local2, local3)
            local6 = treenew(arg0, local1, local2, local3, $00)
        EndIf
        positionentity(local4, (local1 + 8.0), (local2 + 8.0), (local3 - 8.5), $00)
    Else
        positionmesh(obj(arg0), local1, local2, local3)
        showentity(obj(arg0))
        entityfx(obj(arg0), $01)
        positionentity(local4, (local1 + 12.0), (local2 + 12.0), (local3 - 12.5), $00)
    EndIf
    editorpoint(local4, local1, (local2 + 8.0), local3)
    renderworld(1.0)
    copyrect($00, $00, $40, $40, $00, $00, backbuffer(), texturebuffer(local0, $00))
    If (obj(arg0) = $00) Then
        If (arg0 <= $04) Then
            treedelete(local6, $00)
            treeclusterdelete(local5, $01)
        EndIf
    Else
        positionmesh(obj(arg0), (- local1), (- local2), (- local3))
        hideentity(obj(arg0))
        entityfx(obj(arg0), $00)
    EndIf
    setbuffer(texturebuffer(local0, $00))
    color($00, $00, $00)
    rect($00, $00, $40, $40, $00)
    setbuffer(backbuffer())
    freeentity(local4)
    Return local0
    Return $00
End Function
