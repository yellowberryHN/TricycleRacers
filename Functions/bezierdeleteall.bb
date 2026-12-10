Function bezierdeleteall%()
    Local local0.bezier
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    Return $00
End Function
