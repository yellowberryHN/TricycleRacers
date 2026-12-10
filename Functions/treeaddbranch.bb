Function treeaddbranch%(arg0%, arg1%, arg2%, arg3%, arg4%, arg5#, arg6#, arg7#, arg8%, arg9#, arg10#)
    Local local0%
    Local local1%
    Local local2#
    Local local3#
    Local local4#
    Local local5.treeleaf
    Local local6%
    local0 = createpivot($00)
    positionentity(local0, entityx(arg2, $01), entityy(arg2, $01), entityz(arg2, $01), $00)
    rotateentity(local0, entitypitch(arg2, $01), entityyaw(arg2, $01), entityroll(arg2, $01), $00)
    local1 = $01
    local2 = ((arg6 - arg5) / (Float arg8))
    local3 = (arg7 / (Float arg8))
    If (arg3 = $FFFFFFFF) Then
        scaleentity(local0, arg5, arg5, arg5, $00)
        arg3 = treeaddverts(arg0, arg1, local0, $FFFFFFFF)
    EndIf
    While (local1 <= arg8)
        local4 = ((local2 * (Float local1)) + arg5)
        turnentity(local0, arg9, 0.0, arg10, $00)
        scaleentity(local0, local4, local4, local4, $00)
        moveentity(local0, 0.0, local3, 0.0)
        arg3 = treeaddverts(arg0, arg1, local0, arg3)
        local1 = (local1 + $01)
        local5 = (New treeleaf)
        local5\Field0 = entityx(local0, $01)
        local5\Field1 = entityy(local0, $01)
        local5\Field2 = entityz(local0, $01)
    Wend
    If (arg4 > $00) Then
        For local6 = $01 To arg4 Step $01
            turnentity(local0, 0.0, ((360.0 / (Float arg4)) * (Float local6)), 0.0, $00)
            If (local6 = $01) Then
                treeaddbranch(arg0, arg1, local0, arg3, $00, local4, (local4 * 0.5), (arg7 * 0.5), $02, rnd(-34.0, -34.0), rnd(0.0, 0.0))
            Else
                arg3 = treeaddbranch(arg0, arg1, local0, $FFFFFFFF, $00, local4, (local4 * 0.5), (arg7 * 0.5), $02, rnd(-34.0, -34.0), rnd(0.0, 0.0))
            EndIf
        Next
    EndIf
    local5 = (New treeleaf)
    local5\Field0 = entityx(local0, $01)
    local5\Field1 = entityy(local0, $01)
    local5\Field2 = entityz(local0, $01)
    freeentity(local0)
    Return arg3
    Return $00
End Function
