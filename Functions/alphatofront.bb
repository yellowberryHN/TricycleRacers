Function alphatofront%()
    Local local0.alphafont
    Local local1%
    hideentity(alphacamera)
    showentity(alphacamera)
    For local0 = Each alphafont
        For local1 = $00 To $FF Step $01
            If (local0\Field5[local1] <> $00) Then
                hideentity(local0\Field5[local1])
            EndIf
        Next
    Next
    Return $00
End Function
