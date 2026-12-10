Function alphafonttextlines%(arg0.alphagadget, arg1%, arg2%, arg3$, arg4.alphafont, arg5%, arg6%, arg7#, arg8#, arg9%, arg10%)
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
    Local local11$
    Local local12%
    Local local13%
    Local local14%
    Local local15%
    Local local16%
    Local local17%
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
    local5 = (local5 + local3)
    local6 = arg2
    If (arg6 = $01) Then
        local5 = (local5 - (arg10 Sar $01))
    EndIf
    local7 = $00
    local8 = $00
    Repeat
        local9 = instr(arg3, "|", (local8 + $01))
        local10 = (local9 - local8)
        local11 = mid(arg3, (local8 + $01), (local10 - $01))
        local12 = len(local11)
        local13 = arg1
        local14 = local2
        If (arg5 = $01) Then
            local14 = (local14 - ((local12 * arg9) Sar $01))
        EndIf
        For local15 = $01 To local12 Step $01
            local16 = asc(mid(local11, local15, $01))
            local17 = arg4\Field5[local16]
            If (local17 <> $00) Then
                If (local16 <> $20) Then
                    positionmesh(local17, (((Float local13) * local0) + (Float local14)), (((Float local6) * local1) + (Float local5)), 0.0)
                    scalemesh(local17, arg7, arg8, 1.0)
                    addmesh(local17, local4)
                    scalemesh(local17, local0, local1, 1.0)
                    positionmesh(local17, (- (((Float local13) * local0) + (Float local14))), (- (((Float local6) * local1) + (Float local5))), 0.0)
                EndIf
            EndIf
            local14 = (local14 + arg9)
        Next
        local8 = (local8 + local10)
        local7 = (local7 + $01)
        local5 = (local5 + arg10)
    Until (local9 = $00)
    positionmesh(local4, (Float (- arg0\Field4)), (Float (- arg0\Field5)), 0.0)
    positionentity(local4, (Float arg0\Field4), (Float arg0\Field5), 0.0, $00)
    Return local4
    Return $00
End Function
