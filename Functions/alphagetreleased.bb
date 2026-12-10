Function alphagetreleased$(arg0%)
    Local local0.alphagui
    Local local1.alphagadget
    If (arg0 = $00) Then
        For local0 = Each alphagui
            If (local0\Field12 <> Null) Then
                local1 = local0\Field12
                local0\Field12 = Null
                Return local1\Field2
            EndIf
        Next
    Else
        local0 = (Object.alphagui arg0)
        If (local0 = Null) Then
            Return ""
        EndIf
        If (local0\Field12 <> Null) Then
            local1 = local0\Field12
            local0\Field12 = Null
            Return local1\Field2
        EndIf
    EndIf
    Return ""
End Function
