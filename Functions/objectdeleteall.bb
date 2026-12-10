Function objectdeleteall%()
    Local local0.obj
    For local0 = Each obj
        objectdelete(local0, $00)
    Next
    Return $00
End Function
