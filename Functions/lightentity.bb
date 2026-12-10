Function lightentity%(arg0%, arg1%, arg2%, arg3%)
    Local local0%
    Local local1%
    Local local2%
    Local local3%
    Local local4%
    Local local5.light
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11#
    Local local12#
    Local local13#
    Local local14#
    Local local15#
    Local local16#
    Local local17%
    Local local18%
    Local local19%
    arg1 = worldlightcolor(worldskytype, $00)
    arg2 = worldlightcolor(worldskytype, $01)
    arg3 = worldlightcolor(worldskytype, $02)
    local0 = countsurfaces(arg0)
    For local1 = $01 To local0 Step $01
        local2 = getsurface(arg0, local1)
        local3 = (countvertices(local2) - $01)
        For local4 = $00 To local3 Step $01
            vertexcolor(local2, local4, (Float worldambientcolor(worldskytype, $00)), (Float worldambientcolor(worldskytype, $01)), (Float worldambientcolor(worldskytype, $02)), 1.0)
        Next
    Next
    For local5 = Each light
        If (local5\Field7 = $00) Then
            local6 = local5\Field3
            For local1 = $01 To local0 Step $01
                local2 = getsurface(arg0, local1)
                local3 = (countvertices(local2) - $01)
                For local4 = $00 To local3 Step $01
                    local7 = (vertexx(local2, local4) - local5\Field0)
                    local8 = (vertexy(local2, local4) - local5\Field1)
                    local9 = (vertexz(local2, local4) - local5\Field2)
                    local10 = sqr((((local7 * local7) + (local8 * local8)) + (local9 * local9)))
                    If (local6 > local10) Then
                        local11 = vertexnx(local2, local4)
                        local12 = vertexny(local2, local4)
                        local13 = vertexnz(local2, local4)
                        local14 = sqr((((local11 * local11) + (local12 * local12)) + (local13 * local13)))
                        local11 = (local11 / local14)
                        local12 = (local12 / local14)
                        local13 = (local13 / local14)
                        local7 = ((- local7) / local10)
                        local8 = ((- local8) / local10)
                        local9 = ((- local9) / local10)
                        local15 = (((local11 * local7) + (local12 * local8)) + (local13 * local9))
                        If (0.0 < local15) Then
                            local16 = ((1.0 - (local10 / local6)) * 2.0)
                            local17 = (Int ((((Float local5\Field4) * local16) * local15) + vertexred(local2, local4)))
                            local18 = (Int ((((Float local5\Field5) * local16) * local15) + vertexgreen(local2, local4)))
                            local19 = (Int ((((Float local5\Field6) * local16) * local15) + vertexblue(local2, local4)))
                            If (local17 > $FF) Then
                                local17 = $FF
                            EndIf
                            If (local18 > $FF) Then
                                local18 = $FF
                            EndIf
                            If (local19 > $FF) Then
                                local19 = $FF
                            EndIf
                            vertexcolor(local2, local4, (Float local17), (Float local18), (Float local19), 1.0)
                        EndIf
                    EndIf
                Next
            Next
        EndIf
    Next
    Return $00
End Function
