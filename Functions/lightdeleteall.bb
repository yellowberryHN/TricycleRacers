Function lightdeleteall%()
    Local local0.light
    For local0 = Each light
        lightdelete(local0)
    Next
    Delete Each lightdirectx
    Return $00
End Function
