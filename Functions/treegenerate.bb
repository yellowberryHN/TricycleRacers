Function treegenerate%(arg0#, arg1#, arg2#, arg3.treecluster, arg4#, arg5#, arg6#, arg7%, arg8%, arg9#, arg10%, arg11%, arg12%)
    Local local0%
    Local local1%
    Local local2%
    Local local3.treeleaf
    arg4 = (arg4 * 1.5)
    arg5 = (arg5 * 1.5)
    arg6 = (arg6 * 1.5)
    local0 = createpivot($00)
    positionentity(local0, arg0, arg1, arg2, $00)
    scaleentity(local0, arg5, arg5, arg5, $00)
    local1 = treeaddverts(arg3\Field4, arg3\Field5, local0, $FFFFFFFF)
    moveentity(local0, 0.0, arg4, 0.0)
    scaleentity(local0, (arg5 * 0.9), (arg5 * 0.9), (arg5 * 0.9), $00)
    local1 = treeaddverts(arg3\Field4, arg3\Field5, local0, local1)
    For local2 = $01 To arg7 Step $01
        rotateentity(local0, 0.0, ((360.0 / (Float arg7)) * (Float local2)), 0.0, $00)
        If (local2 = $01) Then
            treeaddbranch(arg3\Field4, arg3\Field5, local0, local1, (Int rnd(2.0, 5.0)), (arg5 * 0.9), 0.1, arg6, $02, rnd(-40.0, -20.0), rnd(-10.0, 10.0))
        Else
            local1 = treeaddbranch(arg3\Field4, arg3\Field5, local0, $FFFFFFFF, (Int rnd(2.0, 5.0)), (arg5 * 0.7), 0.1, arg6, $02, rnd(-40.0, -20.0), rnd(-10.0, 10.0))
        EndIf
    Next
    If (0.001 < arg9) Then
        For local3 = Each treeleaf
            scaleentity(local0, (3.0 * arg9), (3.0 * arg9), (3.0 * arg9), $00)
            positionentity(local0, local3\Field0, local3\Field1, local3\Field2, $01)
            rotateentity(local0, rnd(-60.0, 60.0), rnd(360.0, 0.0), rnd(360.0, 0.0), $00)
            tformpoint(-1.0, -1.0, 0.0, local0, arg3\Field6)
            local1 = addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 0.0, 1.0, 1.0)
            tformpoint(-1.0, 1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 0.0, 0.0, 1.0)
            tformpoint(1.0, 1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 1.0, 0.0, 1.0)
            tformpoint(1.0, -1.0, 0.0, local0, arg3\Field6)
            addvertex(arg3\Field7, tformedx(), tformedy(), tformedz(), 1.0, 1.0, 1.0)
            addtriangle(arg3\Field7, (local1 + $00), (local1 + $01), (local1 + $02))
            addtriangle(arg3\Field7, (local1 + $00), (local1 + $02), (local1 + $03))
            addtriangle(arg3\Field7, (local1 + $02), (local1 + $01), (local1 + $00))
            addtriangle(arg3\Field7, (local1 + $03), (local1 + $02), (local1 + $00))
        Next
    EndIf
    Delete Each treeleaf
    freeentity(local0)
    Return $00
End Function
