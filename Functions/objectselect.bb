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
