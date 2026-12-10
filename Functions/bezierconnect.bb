Function bezierconnect%()
    Local local0.bezier
    Local local1.bezier
    Local local2#
    Local local3#
    Local local4#
    For local0 = Each bezier
        local0\Field5 = Null
        local0\Field4 = Null
        For local1 = Each bezier
            If (local0 <> local1) Then
                local2 = (local1\Field0[$00] - local0\Field0[$01])
                local3 = (local1\Field2[$00] - local0\Field2[$01])
                local4 = ((local2 * local2) + (local3 * local3))
                If (16.0 > local4) Then
                    local0\Field5 = local1
                EndIf
                local2 = (local1\Field0[$01] - local0\Field0[$00])
                local3 = (local1\Field2[$01] - local0\Field2[$00])
                local4 = ((local2 * local2) + (local3 * local3))
                If (16.0 > local4) Then
                    local0\Field4 = local1
                EndIf
            EndIf
        Next
    Next
    Return $00
End Function
