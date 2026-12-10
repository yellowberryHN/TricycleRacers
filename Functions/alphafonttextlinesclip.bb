Function alphafonttextlinesclip%(arg0.alphagadget, arg1%, arg2%, arg3%, arg4%, arg5%, arg6%, arg7$, arg8.alphafont, arg9%, arg10%, arg11#, arg12#, arg13%, arg14%)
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
    Local local18%
    Local local19%
    Local local20%
    Local local21%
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
    local5 = (local5 + local3)
    local6 = arg6
    If (arg10 = $01) Then
        local5 = (local5 - (arg14 Sar $01))
    EndIf
    local7 = $00
    local8 = $00
    Repeat
        local9 = instr(arg7, "|", (local8 + $01))
        local10 = (local9 - local8)
        local11 = mid(arg7, (local8 + $01), (local10 - $01))
        local12 = len(local11)
        local13 = arg5
        local14 = local2
        If (arg9 = $01) Then
            local14 = (local14 - ((local12 * arg13) Sar $01))
        EndIf
        For local15 = $01 To local12 Step $01
            local16 = (Int (((Float local13) * local0) + (Float local14)))
            local17 = (Int (((Float local6) * local1) + (Float local5)))
            local18 = (Int ((Float (local16 - local2)) * arg11))
            local19 = (Int ((Float (local17 - local3)) * arg12))
            If (local18 >= arg1) Then
                If (local19 >= arg2) Then
                    If ((Float (arg1 + arg3)) >= (((Float arg13) * arg11) + (Float local18))) Then
                        If ((Float (arg2 + arg4)) >= (((Float arg14) * arg12) + (Float local19))) Then
                            local20 = asc(mid(local11, local15, $01))
                            local21 = arg8\Field5[local20]
                            If (local21 <> $00) Then
                                If (local20 <> $20) Then
                                    positionmesh(local21, (((Float local13) * local0) + (Float local14)), (((Float local6) * local1) + (Float local5)), 0.0)
                                    scalemesh(local21, arg11, arg12, 1.0)
                                    addmesh(local21, local4)
                                    scalemesh(local21, local0, local1, 1.0)
                                    positionmesh(local21, (- (((Float local13) * local0) + (Float local14))), (- (((Float local6) * local1) + (Float local5))), 0.0)
                                EndIf
                            EndIf
                        EndIf
                    EndIf
                EndIf
            EndIf
            local14 = (local14 + arg13)
        Next
        local8 = (local8 + local10)
        local7 = (local7 + $01)
        local5 = (local5 + arg14)
    Until (local9 = $00)
    positionmesh(local4, (Float (- arg0\Field4)), (Float (- arg0\Field5)), 0.0)
    positionentity(local4, (Float arg0\Field4), (Float arg0\Field5), 0.0, $00)
    Return local4
    Return $00
End Function
