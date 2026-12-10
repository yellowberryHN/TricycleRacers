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
