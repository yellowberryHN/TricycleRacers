Function treeclusterdelete%(arg0.treecluster, arg1%)
    freeentity(arg0\Field4)
    freeentity(arg0\Field6)
    Delete arg0
    If (arg1 = $01) Then
        treeupdate()
    EndIf
    Return $00
End Function
