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
