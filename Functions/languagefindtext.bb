Function languagefindtext$(arg0$)
    Local local0%
    If (arg0 = "") Then
        Return ""
    EndIf
    For local0 = $00 To $5A Step $01
        If (languagetext(local0, $00) = arg0) Then
            Return languagetext(local0, $01)
        EndIf
    Next
    Return ""
    Return ""
End Function
