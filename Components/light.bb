Dialect "secure"

Type light
    Field Field0#
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
    Field Field8.particle
End Type

Type lightdirectx
    Field Field0#
    Field Field1#
    Field Field2#
    Field Field3#
    Field Field4%
    Field Field5%
    Field Field6%
    Field Field7%
End Type

Dim lightdirectx%($06)
Dim worldambientcolor%($09, $02)
Dim worldlightcolor%($09, $02)
Dim worldcyclelightalpha#($09)

Function lightclear%()
    Local local0%
    For local0 = $00 To $05 Step $01
        If (lightdirectx(local0) <> $00) Then
            freeentity(lightdirectx(local0))
            lightdirectx(local0) = $00
        EndIf
    Next
    Return $00
End Function

Function lightdelete%(arg0.light)
    If (arg0\Field8 <> Null) Then
        particledelete(arg0\Field8)
    EndIf
    Delete arg0
    Return $00
End Function

Function lightdeleteall%()
    Local local0.light
    For local0 = Each light
        lightdelete(local0)
    Next
    Delete Each lightdirectx
    Return $00
End Function

Function lightdirectxnew.lightdirectx(arg0#, arg1#, arg2#, arg3#, arg4%, arg5%, arg6%)
    Local local0.lightdirectx
    local0 = (New lightdirectx)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = arg4
    local0\Field5 = arg5
    local0\Field6 = arg6
    Return local0
    Return Null
End Function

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

Function lightinit%()
    Local local0%
    lightclear()
    For local0 = $00 To $05 Step $01
    Next
    Return $00
End Function

Function lightnew.light(arg0#, arg1#, arg2#, arg3#, arg4%, arg5%, arg6%)
    Local local0.light
    local0 = (New light)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = arg4
    local0\Field5 = arg5
    local0\Field6 = arg6
    local0\Field8 = particlestaticnew(local0\Field0, local0\Field1, local0\Field2, 4.0, 4.0, $FF, $FF, $FF, 1.0)
    Return local0
    Return Null
End Function

Function lightupdate%(arg0#, arg1#, arg2#)
    Local local0.lightdirectx
    Local local1%
    Local local2.lightdirectx
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    For local0 = Each lightdirectx
        local0\Field7 = $00
    Next
    For local1 = $00 To $05 Step $01
        local2 = Null
        local3 = 10000000.0
        For local0 = Each lightdirectx
            If (local0\Field7 = $00) Then
                local4 = (arg0 - local0\Field0)
                local5 = (arg1 - local0\Field1)
                local6 = (arg2 - local0\Field2)
                local7 = (((local4 * local4) + (local5 * local5)) + (local6 * local6))
                If (local3 > local7) Then
                    local3 = local7
                    local2 = local0
                EndIf
            EndIf
        Next
        If (local2 <> Null) Then
            local2\Field7 = $01
            If (lightdirectx(local1) <> $00) Then
                freeentity(lightdirectx(local1))
            EndIf
            lightdirectx(local1) = createlight($02, $00)
            positionentity(lightdirectx(local1), local2\Field0, local2\Field1, local2\Field2, $01)
            lightrange(lightdirectx(local1), (local2\Field3 / 2.0))
        EndIf
    Next
    Return $00
End Function
