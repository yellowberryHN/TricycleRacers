Function objectcanplace%(arg0#, arg1#, arg2#)
    Local local0.obj
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    For local0 = Each obj
        local1 = (local0\Field1 - arg0)
        local2 = (local0\Field2 - arg1)
        local3 = (local0\Field3 - arg2)
        local4 = (((local1 * local1) + (local2 * local2)) + (local3 * local3))
        local5 = (local0\Field5 * local0\Field5)
        If (local5 >= local4) Then
            Return $00
        EndIf
    Next
    Return $01
    Return $00
End Function
