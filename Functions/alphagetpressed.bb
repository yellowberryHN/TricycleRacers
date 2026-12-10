Function alphagetpressed$(arg0%)
    Local local0.alphagui
    If (alphamousedown = $01) Then
        If (arg0 = $00) Then
            For local0 = Each alphagui
                If (local0\Field9 <> Null) Then
                    Return local0\Field9\Field2
                EndIf
            Next
        Else
            local0 = (Object.alphagui arg0)
            If (local0 = Null) Then
                Return ""
            EndIf
            If (local0\Field9 <> Null) Then
                Return local0\Field9\Field2
            EndIf
        EndIf
    EndIf
    Return ""
End Function
