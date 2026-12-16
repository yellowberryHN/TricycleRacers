Dialect "secure"

Type obj
    Field Field0%
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4#
    Field Field5#
    Field Field6%
    Field Field7.tree
End Type

Global maxobjects%
Global objselectcube%
Global objshadow%
Global objshadowsurface%
Global objshadowtexture%

Dim objecttexture%($0A)
Dim objectmesh%($0A)
Dim objectsurface%($0A)
Dim objectpreview%($0A)
Dim obj%($0A)

Function objectaddto%(arg0.obj, arg1%)
    If (arg0\Field0 <= $04) Then
        arg0\Field7 = treenew(arg0\Field0, arg0\Field1, arg0\Field2, arg0\Field3, arg1)
    EndIf
    Return $00
End Function

Function objectcanplace%(arg0#, arg1#, arg2#)
    Local local0.obj
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    For local0 = Each obj
        local1 = (local0\Field1 - arg0)
        local2 = (local0\Field2 - arg1)
        local3 = (local0\Field3 - arg2)
        local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
        local5 = (local0\Field5 * local0\Field5)
        If (local5 >= local4) Then
            Return $00
        EndIf
    Next
    Return $01
    Return $00
End Function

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

Function objectdelete%(arg0.obj, arg1%)
    If (arg0\Field7 <> Null) Then
        treedelete(arg0\Field7, arg1)
    EndIf
    Delete arg0
    If (arg1 = $01) Then
        objectupdate()
    EndIf
    Return $00
End Function

Function objectdeleteall%()
    Local local0.obj
    For local0 = Each obj
        objectdelete(local0, $00)
    Next
    Return $00
End Function

Function objectinit%()
    Local local0%
    Local local1%
    Local local2%
    objectclear()
    maxobjects = $64
    While (filetype((("Gfx\object" + (Str maxobjects)) + ".png")) <> $01)
        maxobjects = (maxobjects - $01)
    Wend
    Dim objecttexture%(maxobjects)
    Dim objectmesh%(maxobjects)
    Dim objectsurface%(maxobjects)
    Dim objectpreview%(maxobjects)
    Dim obj%(maxobjects)
    For local0 = $00 To maxobjects Step $01
        If (filetype((("Gfx\object" + (Str local0)) + ".3ds")) = $01) Then
            objecttexture(local0) = loadtexture((("Gfx\object" + (Str local0)) + ".png"), $01)
            obj(local0) = loadmesh((("Gfx\object" + (Str local0)) + ".3ds"), $00)
            rotatemesh(obj(local0), -90.0, 0.0, 0.0)
            hideentity(obj(local0))
            entitytexture(obj(local0), objecttexture(local0), $00, $00)
        Else
            obj(local0) = $00
        EndIf
    Next
    objshadowtexture = loadtexture("Gfx\objectshadow.png", $03)
    objshadow = createmesh($00)
    entityblend(objshadow, $02)
    entityalpha(objshadow, 1.0)
    objshadowsurface = createsurface(objshadow, $00)
    entitytexture(objshadow, objshadowtexture, $00, $00)
    objselectcube = createcube($00)
    positionmesh(objselectcube, 0.0, 1.0, 0.0)
    scaleentity(objselectcube, 7.5, 7.5, 7.5, $00)
    entityalpha(objselectcube, 0.2)
    entitycolor(objselectcube, 255.0, 0.0, 0.0)
    hideentity(objselectcube)
    treeinit()
    For local0 = $00 To maxobjects Step $01
        objectpreview(local0) = objectcreatepreview(local0)
    Next
    For local1 = $100 To $300 Step $100
        For local2 = $100 To $300 Step $100
            treecluster($00, (Float local1), 0.0, (Float local2))
            treecluster($01, (Float local1), 0.0, (Float local2))
            treecluster($02, (Float local1), 0.0, (Float local2))
            treecluster($03, (Float local1), 0.0, (Float local2))
            treecluster($04, (Float local1), 0.0, (Float local2))
        Next
    Next
    Return $00
End Function

Function objectnew.obj(arg0%, arg1#, arg2#, arg3#, arg4#, arg5%)
    Local local0.obj
    If (arg0 > maxobjects) Then
        Return Null
    EndIf
    local0 = (New obj)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field5 = arg4
    local0\Field4 = rnd(0.0, 360.0)
    local0\Field6 = arg5
    objectaddto(local0, $00)
    objectupdate()
    positionentity(objselectcube, local0\Field1, local0\Field2, local0\Field3, $00)
    showentity(objselectcube)
    Return local0
    Return Null
End Function

Function objectreposition%()
    Local local0.obj
    For local0 = Each obj
        linepick(local0\Field1, 500.0, local0\Field3, 0.0, -600.0, 0.0, 0.0)
        local0\Field1 = pickedx()
        local0\Field2 = pickedy()
        local0\Field3 = pickedz()
        If (local0\Field7 <> Null) Then
            treemove(local0\Field7, local0\Field1, local0\Field2, local0\Field3, $01)
        EndIf
        If (-10.0 > local0\Field2) Then
            objectdelete(local0, $01)
        EndIf
    Next
    objectupdate()
    Return $00
End Function

Function objectselect.obj(arg0%, arg1%, arg2%)
    Local local0%
    Local local1%
    Local local2.obj
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    For local0 = $00 To maxobjects Step $01
        If (objectmesh(local0) <> $00) Then
            entitypickmode(objectmesh(local0), $02, $01)
        EndIf
    Next
    local1 = camerapick(arg0, (Float arg1), (Float arg2))
    If (local1 <> $00) Then
        For local2 = Each obj
            local3 = (local2\Field1 - pickedx())
            local4 = (local2\Field2 - pickedy())
            local5 = (local2\Field3 - pickedz())
            local6 = (((local3 * local3) + (local4 * local4)) + (local5 * local5))
            local7 = (local2\Field5 * local2\Field5)
            If (local7 >= local6) Then
                For local0 = $00 To maxobjects Step $01
                    If (objectmesh(local0) <> $00) Then
                        entitypickmode(objectmesh(local0), $00, $01)
                    EndIf
                Next
                positionentity(objselectcube, local2\Field1, local2\Field2, local2\Field3, $00)
                showentity(objselectcube)
                Return local2
            EndIf
        Next
    EndIf
    For local0 = $00 To maxobjects Step $01
        If (objectmesh(local0) <> $00) Then
            entitypickmode(objectmesh(local0), $00, $01)
        EndIf
    Next
    hideentity(objselectcube)
    Return Null
    Return Null
End Function

Function objectupdate%()
    Local local0%
    Local local1.obj
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8#
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17#
    Local local18#
    Local local19#
    Local local20%
    Local local21%
    For local0 = $00 To maxobjects Step $01
        If (objectmesh(local0) <> $00) Then
            freeentity(objectmesh(local0))
            objectmesh(local0) = $00
        EndIf
    Next
    If (objshadow <> $00) Then
        freeentity(objshadow)
        objshadow = $00
    EndIf
    For local1 = Each obj
        If (obj(local1\Field0) <> $00) Then
            If (objectmesh(local1\Field0) = $00) Then
                objectmesh(local1\Field0) = createmesh($00)
                objectsurface(local1\Field0) = createsurface(objectmesh(local1\Field0), $00)
                entitytexture(objectmesh(local1\Field0), objecttexture(local1\Field0), $00, $00)
            EndIf
        EndIf
        If (objshadow = $00) Then
            objshadow = createmesh($00)
            entityblend(objshadow, $01)
            entityalpha(objshadow, 0.5)
            objshadowsurface = createsurface(objshadow, $00)
            entitytexture(objshadow, objshadowtexture, $00, $00)
        EndIf
        If (obj(local1\Field0) <> $00) Then
            positionmesh(obj(local1\Field0), local1\Field1, local1\Field2, local1\Field3)
            addmesh(obj(local1\Field0), objectmesh(local1\Field0))
            positionmesh(obj(local1\Field0), (- local1\Field1), (- local1\Field2), (- local1\Field3))
        EndIf
        local2 = createpivot($00)
        local3 = createpivot(local2)
        positionentity(local3, ((- local1\Field5) / 4.0), 0.0, ((- local1\Field5) / 4.0), $00)
        local4 = createpivot(local2)
        positionentity(local4, (local1\Field5 / 4.0), 0.0, ((- local1\Field5) / 4.0), $00)
        local5 = createpivot(local2)
        positionentity(local5, (local1\Field5 / 4.0), 0.0, (local1\Field5 / 4.0), $00)
        local6 = createpivot(local2)
        positionentity(local6, ((- local1\Field5) / 4.0), 0.0, (local1\Field5 / 4.0), $00)
        local7 = linepick(local1\Field1, 500.0, local1\Field3, 0.0, -1000.0, 0.0, 0.0)
        If (local7 <> $00) Then
            positionentity(local2, local1\Field1, local1\Field2, local1\Field3, $00)
            aligntovector(local2, pickednx(), pickedny(), pickednz(), $02, 1.0)
            local8 = entityx(local3, $01)
            local9 = entityy(local3, $01)
            local10 = entityz(local3, $01)
            local7 = linepick(local8, 500.0, local10, 0.0, -1000.0, 0.0, 0.0)
            If (local7 <> $00) Then
                local9 = pickedy()
            EndIf
            local11 = entityx(local4, $01)
            local12 = entityy(local4, $01)
            local13 = entityz(local4, $01)
            local7 = linepick(local11, 500.0, local13, 0.0, -1000.0, 0.0, 0.0)
            If (local7 <> $00) Then
                local12 = pickedy()
            EndIf
            local14 = entityx(local5, $01)
            local15 = entityy(local5, $01)
            local16 = entityz(local5, $01)
            local7 = linepick(local14, 500.0, local16, 0.0, -1000.0, 0.0, 0.0)
            If (local7 <> $00) Then
                local15 = pickedy()
            EndIf
            local17 = entityx(local6, $01)
            local18 = entityy(local6, $01)
            local19 = entityz(local6, $01)
            local7 = linepick(local17, 500.0, local19, 0.0, -1000.0, 0.0, 0.0)
            If (local7 <> $00) Then
                local18 = pickedy()
            EndIf
            local20 = addvertex(objshadowsurface, local8, (local9 + 0.1), local10, 0.0, 1.0, 1.0)
            addvertex(objshadowsurface, local11, (local12 + 0.1), local13, 1.0, 1.0, 1.0)
            addvertex(objshadowsurface, local14, (local15 + 0.1), local16, 1.0, 0.0, 1.0)
            addvertex(objshadowsurface, local17, (local18 + 0.1), local19, 0.0, 0.0, 1.0)
            addtriangle(objshadowsurface, local20, (local20 + $02), (local20 + $01))
            addtriangle(objshadowsurface, local20, (local20 + $03), (local20 + $02))
        EndIf
        freeentity(local3)
        freeentity(local4)
        freeentity(local5)
        freeentity(local6)
        freeentity(local2)
    Next
    For local0 = $00 To maxobjects Step $01
        If (objectmesh(local0) <> $00) Then
            If (obj(local0) <> $00) Then
                entitytype(objectmesh(local0), local21, $00)
            EndIf
            updatenormals(objectmesh(local0))
        EndIf
    Next
    treeupdate()
    treeclustersettype(local21)
    Return $00
End Function
