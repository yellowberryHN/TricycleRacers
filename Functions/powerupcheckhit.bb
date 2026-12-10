Function powerupcheckhit.powerup(arg0#, arg1#, arg2#, arg3#)
    Local local0#
    Local local1.powerup
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    local0 = (arg3 * arg3)
    For local1 = Each powerup
        If (local1\Field5 = $00) Then
            local2 = (local1\Field0 - arg0)
            local3 = (local1\Field1 - arg1)
            local4 = (local1\Field2 - arg2)
            local5 = (((local2 * local2) + (local3 * local3)) + (local4 * local4))
            If (local0 > local5) Then
                Return local1
            EndIf
        EndIf
    Next
    Return Null
    Return Null
End Function
