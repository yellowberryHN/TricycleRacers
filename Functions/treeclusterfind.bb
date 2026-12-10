Function treeclusterfind.treecluster(arg0%, arg1#, arg2#, arg3#)
    Local local0#
    Local local1.treecluster
    Local local2.treecluster
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    local0 = 1000000.0
    local1 = (First treecluster)
    For local2 = Each treecluster
        If (local2\Field0 = arg0) Then
            local3 = (arg1 - local2\Field1)
            local4 = (arg2 - local2\Field2)
            local5 = (arg3 - local2\Field3)
            local6 = (((local3 * local3) + (local4 * local4)) + (local5 * local5))
            If (local0 > local6) Then
                local1 = local2
                local0 = local6
            EndIf
        EndIf
    Next
    Return local1
    Return Null
End Function
