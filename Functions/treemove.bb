Function treemove%(arg0.tree, arg1#, arg2#, arg3#, arg4%)
    arg0\Field1 = arg1
    arg0\Field2 = arg2
    arg0\Field3 = arg3
    If (arg4 = $00) Then
        treeupdate()
    EndIf
    Return $00
End Function
