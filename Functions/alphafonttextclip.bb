Function alphafonttextclip%(arg0.alphagadget, arg1%, arg2%, arg3%, arg4%, arg5%, arg6%, arg7$, arg8.alphafont, arg9%, arg10%, arg11#, arg12#, arg13%, arg14%)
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
    Local local11%
    Local local12%
    Local local13%
    Local local14%
    If (arg13 = $00) Then
        arg13 = arg8\Field8
    EndIf
    If (arg14 = $00) Then
        arg14 = arg8\Field9
    EndIf
    local0 = (1.0 / arg11)
    local1 = (1.0 / arg12)
    local2 = (Int ((- (arg8\Field10 - (Float arg13))) / 2.0))
    local3 = (Int ((- (arg8\Field11 - (Float arg14))) / 2.0))
    local4 = createmesh(alphacamerapivot)
    local5 = len(arg7)
    local6 = (local6 + local2)
    local7 = (local7 + local3)
    If (arg9 = $01) Then
        local6 = (local6 - ((local5 * arg13) Sar $01))
    EndIf
    If (arg10 = $01) Then
        local7 = (local7 - (arg14 Sar $01))
    EndIf
    For local8 = $01 To local5 Step $01
        local9 = (Int (((Float arg5) * local0) + (Float local6)))
        local10 = (Int (((Float arg6) * local1) + (Float local7)))
        local11 = (Int ((Float (local9 - local2)) * arg11))
        local12 = (Int ((Float (local10 - local3)) * arg12))
        If (local11 >= arg1) Then
            If (local12 >= arg2) Then
                If ((Float (arg1 + arg3)) >= (((Float arg13) * arg11) + (Float local11))) Then
                    If ((Float (arg2 + arg4)) >= (((Float arg14) * arg12) + (Float local12))) Then
                        local13 = asc(mid(arg7, local8, $01))
                        local14 = arg8\Field5[local13]
                        If (local13 <> $20) Then
                            If (local14 <> $00) Then
                                positionmesh(local14, (Float local9), (Float local10), 0.0)
                                scalemesh(local14, arg11, arg12, 1.0)
                                addmesh(local14, local4)
                                scalemesh(local14, local0, local1, 1.0)
                                positionmesh(local14, (Float (- local9)), (Float (- local10)), 0.0)
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
        EndIf
        local6 = (local6 + arg13)
    Next
    positionmesh(local4, (Float (- arg0\Field4)), (Float (- arg0\Field5)), 0.0)
    positionentity(local4, (Float arg0\Field4), (Float arg0\Field5), 0.0, $00)
    Return local4
    Return $00
End Function
