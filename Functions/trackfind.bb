Function trackfind.trackpiece(arg0#, arg1#, arg2#)
    Local local0.trackpiece
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6.trackpiece
    local0 = (First trackpiece)
    local1 = (arg0 - local0\Field0)
    local2 = (arg1 - local0\Field1)
    local3 = (arg2 - local0\Field2)
    local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
    local5 = local4
    For local6 = Each trackpiece
        local1 = (arg0 - local6\Field0)
        local2 = (arg1 - local6\Field1)
        local3 = (arg2 - local6\Field2)
        local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
        If (local5 > local4) Then
            local5 = local4
            local0 = local6
        EndIf
    Next
    Return local0
    Return Null
End Function
