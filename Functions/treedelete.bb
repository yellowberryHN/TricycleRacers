Function treedelete%(arg0.tree, arg1%)
    Delete arg0
    If (arg1 = $01) Then
        treeupdate()
    EndIf
    Return $00
End Function
