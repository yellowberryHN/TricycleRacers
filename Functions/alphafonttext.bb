Function alphafonttext%(arg0.alphagadget, arg1%, arg2%, arg3$, arg4.alphafont, arg5%, arg6%, arg7#, arg8#, arg9%, arg10%)
    Local local0#
    Local local1#
    Local local2%
    Local local3%
    Local local4%
    Local local5%
    Local local6%
    Local local7%
    Local local8%
    Local local9%
    Local local10%
    If (arg9 = $00) Then
        arg9 = arg4\Field8
    EndIf
    If (arg10 = $00) Then
        arg10 = arg4\Field9
    EndIf
    local0 = (1.0 / arg7)
    local1 = (1.0 / arg8)
    local2 = (Int ((- (arg4\Field10 - (Float arg9))) / 2.0))
    local3 = (Int ((- (arg4\Field11 - (Float arg10))) / 2.0))
    local4 = createmesh(alphacamerapivot)
    local5 = len(arg3)
    local6 = (local6 + local2)
    local7 = (local7 + local3)
    If (arg5 = $01) Then
        local6 = (local6 - ((local5 * arg9) Sar $01))
    EndIf
    If (arg6 = $01) Then
        local7 = (local7 - (arg10 Sar $01))
    EndIf
    For local8 = $01 To local5 Step $01
        local9 = asc(mid(arg3, local8, $01))
        local10 = arg4\Field5[local9]
        If (local10 <> $00) Then
            If (local9 <> $20) Then
                positionmesh(local10, (((Float arg1) * local0) + (Float local6)), (((Float arg2) * local1) + (Float local7)), 0.0)
                scalemesh(local10, arg7, arg8, 1.0)
                addmesh(local10, local4)
                scalemesh(local10, local0, local1, 1.0)
                positionmesh(local10, (- (((Float arg1) * local0) + (Float local6))), (- (((Float arg2) * local1) + (Float local7))), 0.0)
            EndIf
        EndIf
        local6 = (local6 + arg9)
    Next
    positionmesh(local4, (Float (- arg0\Field4)), (Float (- arg0\Field5)), 0.0)
    positionentity(local4, (Float arg0\Field4), (Float arg0\Field5), 0.0, $00)
    Return local4
    Return $00
End Function
