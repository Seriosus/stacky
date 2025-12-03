package com.lyra.stacky.testData

val detailedFeedData = """[
    {
        "post": {
            "id": "c3363cd5-c019-4d9a-a5cb-d7e4e1d1bff5",
            "authorId": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "body": "Me amo, pero con lag ❤️‍🔥",
            "createdAt": 1755656796434,
            "lastUpdatedAt": 1755660680700
        },
        "reactions": {
            "total": 9963,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3238
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6725
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "c3363cd5-c019-4d9a-a5cb-d7e4e1d1bff5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "aa719798-4f94-4286-8241-6495e4a0378a",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1755666182600,
                    "lastUpdatedAt": 1755661053548
                },
                "media": [],
                "reactions": {
                    "total": 11914,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9935
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1979
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "c3363cd5-c019-4d9a-a5cb-d7e4e1d1bff5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
                    "userName": "tommy",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "4d98fed2-910b-495e-abe0-941819129497",
                    "body": "No me odio, solo no me haría merge 🤝",
                    "createdAt": 1755660333344,
                    "lastUpdatedAt": 1755660615971
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "c3363cd5-c019-4d9a-a5cb-d7e4e1d1bff5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "c7b0d025-face-49a3-9025-98089d84e085",
                    "body": "El bug más difícil de arreglar es uno mismo 🪞",
                    "createdAt": 1755665818690,
                    "lastUpdatedAt": 1755659472811
                },
                "media": [],
                "reactions": {
                    "total": 6033,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 72
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5961
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "userName": "marie",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "40efb4ef-5500-4f5b-bb93-71388d3fa312",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "La soledad tiene mejor UX que algunas apps 😒",
            "createdAt": 1756549799203,
            "lastUpdatedAt": 1756556916675
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "Amo cuando la vida hace push sin avisar 😩",
            "createdAt": 1756889324657,
            "lastUpdatedAt": 1756893545188
        },
        "reactions": {
            "total": 12656,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 5840
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6816
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "d9ddf52e-129f-4ee1-ae3a-2293dd7302bb",
                    "body": "La soledad tiene mejor UX que algunas apps 😒",
                    "createdAt": 1756894062587,
                    "lastUpdatedAt": 1756895135256
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "0a803f0d-0deb-4314-b9cc-e92ad8231e17",
                    "body": "Compilo mis sentimientos en silencio 🧘‍♂️",
                    "createdAt": 1756894737342,
                    "lastUpdatedAt": 1756892246869
                },
                "media": [],
                "reactions": {
                    "total": 7219,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 133
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7086
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": [
            {
                "id": "e871c488-ad2c-495b-bcd3-415a79e92e40",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "thumbnailUrl": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "parentId": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
                "parentType": "POST"
            },
            {
                "id": "cceb135a-4af8-4226-9b2c-513a5d065ee1",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "thumbnailUrl": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "parentId": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
                "parentType": "POST"
            },
            {
                "id": "d5bede1d-3d18-4be4-b3b3-a13d7d131955",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "thumbnailUrl": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                "parentId": "38b582ce-203c-4d2a-bc7a-98ff813cdaff",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "8a06a5cc-acd5-448e-bd23-0801b0ad5549",
            "authorId": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "body": "Amo cuando la vida hace push sin avisar 😩",
            "createdAt": 1752299262294,
            "lastUpdatedAt": 1752304395096
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "userName": "sophia",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "7eb4e160-c909-4369-9100-78d3520d5997",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1748848312572,
            "lastUpdatedAt": 1748852800958
        },
        "reactions": {
            "total": 5948,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2466
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3482
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "7eb4e160-c909-4369-9100-78d3520d5997",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "c6f98dd9-25b5-492a-91de-ee59ded2a582",
                    "body": "Twitter no es red social, es un experimento psicológico sin ética alguna 😭",
                    "createdAt": 1748849708074,
                    "lastUpdatedAt": 1748853519241
                },
                "media": [],
                "reactions": {
                    "total": 7690,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6969
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 721
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "7eb4e160-c909-4369-9100-78d3520d5997",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
                    "userName": "leo",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "6ccfdbda-7566-45c6-9cf5-b0e022850c8b",
                    "body": "Ctrl+Alt+Del a mis emociones 😵",
                    "createdAt": 1748850767484,
                    "lastUpdatedAt": 1748850845682
                },
                "media": [],
                "reactions": {
                    "total": 6717,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1504
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5213
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "7eb4e160-c909-4369-9100-78d3520d5997",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "6fad2ff2-933f-47fa-a849-ea5863f4ec53",
                    "body": "Mi autoestima tiene warnings 😬",
                    "createdAt": 1748850302825,
                    "lastUpdatedAt": 1748857604946
                },
                "media": [],
                "reactions": {
                    "total": 10434,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9479
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 955
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": []
    },
    {
        "post": {
            "id": "26e260eb-c470-4fcb-841f-330d7dfe830c",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Soy open source, pero sin soporte 😬",
            "createdAt": 1759503021107,
            "lastUpdatedAt": 1759506997939
        },
        "reactions": {
            "total": 6887,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 624
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6263
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
                    "userName": "jayleen",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "bfc65fe4-9cf2-48da-aee0-b7233435d161",
                    "body": "Soy productivo en teoría y caos en práctica 😬",
                    "createdAt": 1759504652822,
                    "lastUpdatedAt": 1759507435170
                },
                "media": [
                    {
                        "id": "e04c32cf-8004-4e57-ab5e-90b89d3cd83f",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "parentId": "bfc65fe4-9cf2-48da-aee0-b7233435d161",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "6f102975-54d1-4379-b228-2c639a59cdb0",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "parentId": "bfc65fe4-9cf2-48da-aee0-b7233435d161",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 17162,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9834
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7328
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "70f08e97-1864-42b4-b5b9-bcf262deb3c1",
                    "body": "No todos los bugs son del código, algunos vienen del alma 👾",
                    "createdAt": 1759505006080,
                    "lastUpdatedAt": 1759507876162
                },
                "media": [],
                "reactions": {
                    "total": 12592,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7730
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4862
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "28c96ec3-71be-4a24-8632-0b6590ec7c42",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759511961903,
                    "lastUpdatedAt": 1759512471526
                },
                "media": [],
                "reactions": {
                    "total": 10794,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7870
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2924
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": [
            {
                "id": "872b25c1-b4ae-41b1-8912-d3f578e55098",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                "parentType": "POST"
            },
            {
                "id": "12202946-8754-4dd2-8f01-82562e0fc028",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                "parentType": "POST"
            },
            {
                "id": "f989577c-3064-4adf-9a76-8732b0ff57fe",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "26e260eb-c470-4fcb-841f-330d7dfe830c",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "30a3a8d5-bcb1-4c53-b393-fe482ba140a2",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "Las metas son como los commits, siempre las reescribo 😭",
            "createdAt": 1762754493582,
            "lastUpdatedAt": 1762763251663
        },
        "reactions": {
            "total": 8386,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1549
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6837
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "a4345aa0-0525-4ab0-9020-5c5fa8bfb0ca",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "Mi descanso favorito es cerrar los ojos y no pensar 💀",
            "createdAt": 1751526521448,
            "lastUpdatedAt": 1751527484436
        },
        "reactions": {
            "total": 6729,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2189
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4540
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "a4345aa0-0525-4ab0-9020-5c5fa8bfb0ca",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
                    "userName": "jayleen",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "04399a51-60ad-464d-88d2-d803353f6361",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1751534511465,
                    "lastUpdatedAt": 1751533319807
                },
                "media": [],
                "reactions": {
                    "total": 7706,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 95
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7611
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "a4345aa0-0525-4ab0-9020-5c5fa8bfb0ca",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "970ff36e-6dbd-4d89-80b2-b42de756b8c6",
                    "body": "Mi descanso favorito es cerrar los ojos y no pensar 💀",
                    "createdAt": 1751527572409,
                    "lastUpdatedAt": 1751533913510
                },
                "media": [],
                "reactions": {
                    "total": 10723,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7011
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3712
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "a4345aa0-0525-4ab0-9020-5c5fa8bfb0ca",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "5922c4a4-9be1-4bae-bd0f-1ab3996a52f5",
                    "body": "Nada como una depresión con WiFi rápido 💀",
                    "createdAt": 1751529577210,
                    "lastUpdatedAt": 1751529358234
                },
                "media": [
                    {
                        "id": "0c5710cd-7d92-4727-aa9b-17377b663dad",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "5922c4a4-9be1-4bae-bd0f-1ab3996a52f5",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "beab8bf0-a2d1-430e-92d3-e3f50e4b82d7",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "5922c4a4-9be1-4bae-bd0f-1ab3996a52f5",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "d7371470-1b32-41f2-84ec-e4e9f3688544",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "5922c4a4-9be1-4bae-bd0f-1ab3996a52f5",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 6415,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1100
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5315
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "736af201-0fa8-4fe1-acab-0baf488aca52",
            "authorId": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1757159368766,
            "lastUpdatedAt": 1757162206449
        },
        "reactions": {
            "total": 9715,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9696
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 19
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "736af201-0fa8-4fe1-acab-0baf488aca52",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "86d597c5-c929-4fa5-9522-973138f61b7d",
                    "body": "A veces hago push solo para sentir que algo avanza 😩",
                    "createdAt": 1757167652081,
                    "lastUpdatedAt": 1757166977644
                },
                "media": [
                    {
                        "id": "6499b22d-584a-4310-82ab-ab981501bbd3",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "86d597c5-c929-4fa5-9522-973138f61b7d",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "6397cce2-83fe-4e4c-9677-e85cb2e1e3e7",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "86d597c5-c929-4fa5-9522-973138f61b7d",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "bbd3b2a6-3710-4f55-befc-5f5cb6ba8d6e",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "86d597c5-c929-4fa5-9522-973138f61b7d",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 6798,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5950
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 848
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "736af201-0fa8-4fe1-acab-0baf488aca52",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "52df31f4-7fa9-4253-92fa-a252ee7bd8fb",
                    "body": "Si tu ex fue un error, qué fue tu reintento? 💀",
                    "createdAt": 1757162150176,
                    "lastUpdatedAt": 1757162213693
                },
                "media": [],
                "reactions": {
                    "total": 15299,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8788
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6511
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "userName": "sammy",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "779fa9a4-e0c9-452a-bd6b-03091faea404",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "thumbnailUrl": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "parentId": "736af201-0fa8-4fe1-acab-0baf488aca52",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "b9918414-9c15-423e-b3d3-fd40f99f5e5d",
            "authorId": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1749983109874,
            "lastUpdatedAt": 1749983135840
        },
        "reactions": {
            "total": 7102,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 5917
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 1185
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "userName": "sammy",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "72711970-e433-490e-a9e2-63838e211e0a",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "parentId": "b9918414-9c15-423e-b3d3-fd40f99f5e5d",
                "parentType": "POST"
            },
            {
                "id": "e5b5198a-da64-41d1-8071-4c21f8eae67b",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "parentId": "b9918414-9c15-423e-b3d3-fd40f99f5e5d",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "90a7935b-c069-4903-b84e-bed6a4628689",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "No me odio, solo no me haría merge 🤝",
            "createdAt": 1756050723489,
            "lastUpdatedAt": 1756052472940
        },
        "reactions": {
            "total": 9366,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3035
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6331
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "90a7935b-c069-4903-b84e-bed6a4628689",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
                    "userName": "alekz",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "612a8234-2501-443a-8834-96bf02b4e2d6",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1756056430874,
                    "lastUpdatedAt": 1756060008812
                },
                "media": [],
                "reactions": {
                    "total": 11460,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9657
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1803
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "5d35c17e-ed49-43b5-941e-9bfbc28301b7",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1753436832225,
            "lastUpdatedAt": 1753443180789
        },
        "reactions": {
            "total": 9223,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7052
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 2171
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "7e43010f-c078-4678-a582-8b00b1009ba2",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Soy productivo en teoría y caos en práctica 😬",
            "createdAt": 1753748123130,
            "lastUpdatedAt": 1753755320970
        },
        "reactions": {
            "total": 10934,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4338
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6596
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "af8d33c6-30e9-4848-9649-a054576c9c92",
            "authorId": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "body": "La inteligencia artificial no arregla estupidez natural 🤖",
            "createdAt": 1748763348224,
            "lastUpdatedAt": 1748769042250
        },
        "reactions": {
            "total": 12002,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3603
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8399
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "userName": "jena",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "779705a4-cc3e-4e38-a913-f612a4680f54",
            "authorId": "019a6208-e158-76cf-ab54-119ee095c22b",
            "body": "Mi sarcasmo no necesita documentación 📜",
            "createdAt": 1749409933500,
            "lastUpdatedAt": 1749413870937
        },
        "reactions": {
            "total": 3126,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2069
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 1057
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-76cf-ab54-119ee095c22b",
            "userName": "alicia",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "e721e27a-bb1c-4b0d-8b23-d1766403a2ee",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1749146202971,
            "lastUpdatedAt": 1749147845084
        },
        "reactions": {
            "total": 10732,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1015
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9717
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "e721e27a-bb1c-4b0d-8b23-d1766403a2ee",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "612a2f47-0759-426b-85cb-9636da831b1c",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1749148925705,
                    "lastUpdatedAt": 1749153734967
                },
                "media": [],
                "reactions": {
                    "total": 17794,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8430
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9364
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "e721e27a-bb1c-4b0d-8b23-d1766403a2ee",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "28fb8af4-b524-4c7d-a23b-61ae39cbde91",
                    "body": "La inteligencia artificial no arregla estupidez natural 🤖",
                    "createdAt": 1749150699112,
                    "lastUpdatedAt": 1749153937430
                },
                "media": [],
                "reactions": {
                    "total": 4196,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 700
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3496
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "8dc0a936-f180-403a-a2cd-d44166ae763c",
            "authorId": "019a6208-e158-7c10-b881-5a6138c91177",
            "body": "El descanso es un commit que nunca llega 💤",
            "createdAt": 1759504048948,
            "lastUpdatedAt": 1759511660893
        },
        "reactions": {
            "total": 7376,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1966
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5410
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "8dc0a936-f180-403a-a2cd-d44166ae763c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "7aabe275-2fd8-48b8-99fc-5a913bf8a74d",
                    "body": "Todo fine, como un try sin catch 😭",
                    "createdAt": 1759509536713,
                    "lastUpdatedAt": 1759508383241
                },
                "media": [],
                "reactions": {
                    "total": 12320,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8629
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3691
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "8dc0a936-f180-403a-a2cd-d44166ae763c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "35033309-1b71-47aa-ab72-86bf4d3cc1c9",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1759510152338,
                    "lastUpdatedAt": 1759505756931
                },
                "media": [],
                "reactions": {
                    "total": 18887,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9279
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9608
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7c10-b881-5a6138c91177",
            "userName": "nate",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "2cb8b0ba-ac78-44f8-a3c2-ebc72908ac33",
            "authorId": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1759754230274,
            "lastUpdatedAt": 1759757901993
        },
        "reactions": {
            "total": 4095,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3577
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 518
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "userName": "carol",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "4673533b-2ecd-433c-a2e5-8946689bf903",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "A veces hago push solo para sentir que algo avanza 😩",
            "createdAt": 1748323342129,
            "lastUpdatedAt": 1748330955761
        },
        "reactions": {
            "total": 5314,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 29
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5285
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "964fd969-de15-4b18-b114-fc8f56e34519",
            "authorId": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
            "createdAt": 1750241536213,
            "lastUpdatedAt": 1750244214687
        },
        "reactions": {
            "total": 7709,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2976
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4733
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "964fd969-de15-4b18-b114-fc8f56e34519",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-76cf-ab54-119ee095c22b",
                    "userName": "alicia",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "a3282013-2107-493d-a888-6080d221484e",
                    "body": "Error 404: Motivación not found 😭",
                    "createdAt": 1750244300374,
                    "lastUpdatedAt": 1750251498748
                },
                "media": [
                    {
                        "id": "b8869d3c-8db2-4ab7-95bd-2b1ac79c2516",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "a3282013-2107-493d-a888-6080d221484e",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "2167d06d-b42a-4250-b226-f92b37251e9b",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "a3282013-2107-493d-a888-6080d221484e",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "fdfc639b-2dbd-4ed0-a527-356513446ff1",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "a3282013-2107-493d-a888-6080d221484e",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 8954,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4875
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4079
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "964fd969-de15-4b18-b114-fc8f56e34519",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "f3d866a0-6645-44ab-92f4-2368cb705458",
                    "body": "El café no me despierta, solo me mantiene triste con energía ☕",
                    "createdAt": 1750245332711,
                    "lastUpdatedAt": 1750247180801
                },
                "media": [
                    {
                        "id": "b9df14f2-8f93-42ff-bd4c-5ed1c1ea9592",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "f3d866a0-6645-44ab-92f4-2368cb705458",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "3fa1463e-3595-4a58-bf6a-2ac5f0a7e6dc",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "f3d866a0-6645-44ab-92f4-2368cb705458",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "8d0b73f6-43f5-49c1-ac71-e3b8f3a7c88c",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "f3d866a0-6645-44ab-92f4-2368cb705458",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 18141,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9189
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8952
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "userName": "ruben",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "1dc73fcf-d192-4fc0-8bbc-641850c89289",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "El éxito es un branch que aún no mergeo 🔥",
            "createdAt": 1755472660213,
            "lastUpdatedAt": 1755479490403
        },
        "reactions": {
            "total": 11663,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 6881
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4782
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "1dc73fcf-d192-4fc0-8bbc-641850c89289",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
                    "userName": "leo",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "dd7997bb-7bbf-4410-bb4c-202a1ad8c1ff",
                    "body": "Mi sarcasmo no necesita documentación 📜",
                    "createdAt": 1755476612776,
                    "lastUpdatedAt": 1755475275753
                },
                "media": [],
                "reactions": {
                    "total": 12574,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8805
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3769
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "fdc0e644-09cc-4e76-b5c2-fb55fd15794b",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "1dc73fcf-d192-4fc0-8bbc-641850c89289",
                "parentType": "POST"
            },
            {
                "id": "68613549-7fbb-4b5d-9051-18809b11deac",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "1dc73fcf-d192-4fc0-8bbc-641850c89289",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "ee0f1941-725c-475f-a0da-c35cbff700c0",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1748487345515,
            "lastUpdatedAt": 1748490129265
        },
        "reactions": {
            "total": 4854,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2384
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 2470
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": [
            {
                "id": "f67a796d-80f0-40d2-90a3-fb2c57004e0b",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "ee0f1941-725c-475f-a0da-c35cbff700c0",
                "parentType": "POST"
            },
            {
                "id": "74b104fe-8615-41bd-b6bb-07f399aab8a4",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "ee0f1941-725c-475f-a0da-c35cbff700c0",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "c28306a6-cf3a-4a7b-ab0d-ec55acb07322",
            "authorId": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "body": "El bug más difícil de arreglar es uno mismo 🪞",
            "createdAt": 1756019879116,
            "lastUpdatedAt": 1756027379007
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [
            {
                "parent": {
                    "id": "c28306a6-cf3a-4a7b-ab0d-ec55acb07322",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "ae15d207-62d6-4674-948f-56cb9f8f1130",
                    "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
                    "createdAt": 1756026248858,
                    "lastUpdatedAt": 1756027768826
                },
                "media": [],
                "reactions": {
                    "total": 9989,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9304
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 685
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "c28306a6-cf3a-4a7b-ab0d-ec55acb07322",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "8bbb45ad-e8f2-4a83-afc7-da7a9d4b967c",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1756021276950,
                    "lastUpdatedAt": 1756023486248
                },
                "media": [],
                "reactions": {
                    "total": 10531,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6006
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4525
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "c28306a6-cf3a-4a7b-ab0d-ec55acb07322",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "c1785094-988d-4a0e-95f1-1938bb8aea4c",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1756026023055,
                    "lastUpdatedAt": 1756020434826
                },
                "media": [],
                "reactions": {
                    "total": 17478,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9083
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8395
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "userName": "dan",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "79b1b924-8223-4804-9c81-324362b99d49",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "Tengo fe, pero sin dependencias 😇",
            "createdAt": 1757613939385,
            "lastUpdatedAt": 1757623452947
        },
        "reactions": {
            "total": 10740,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7685
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3055
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "89a61883-b2d9-426c-997d-8a164be123b7",
            "authorId": "019a6208-e158-76cf-ab54-119ee095c22b",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1761034608171,
            "lastUpdatedAt": 1761035776272
        },
        "reactions": {
            "total": 18508,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9176
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9332
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "89a61883-b2d9-426c-997d-8a164be123b7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
                    "userName": "sammy",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "c24e1336-a532-453f-981c-1945d7d482db",
                    "body": "El bug soy yo 😩",
                    "createdAt": 1761039270640,
                    "lastUpdatedAt": 1761039504414
                },
                "media": [
                    {
                        "id": "e1316e8c-e93e-40f0-83f7-73b9ac5368c7",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "c24e1336-a532-453f-981c-1945d7d482db",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "62e85af7-dd48-45b1-aa6e-5839180b2e76",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "c24e1336-a532-453f-981c-1945d7d482db",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 12658,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8291
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4367
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "89a61883-b2d9-426c-997d-8a164be123b7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7310-baa7-2c50a62b5129",
                    "userName": "maggie",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "2be6f345-7d37-4c8a-b535-0957cc988880",
                    "body": "Mi productividad depende del humor del universo 🌚",
                    "createdAt": 1761041350382,
                    "lastUpdatedAt": 1761034774210
                },
                "media": [],
                "reactions": {
                    "total": 6281,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 283
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5998
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "89a61883-b2d9-426c-997d-8a164be123b7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "084cbb84-dc41-4b0c-8670-0bde8daab579",
                    "body": "Tengo fe, pero sin dependencias 😇",
                    "createdAt": 1761041811181,
                    "lastUpdatedAt": 1761042695467
                },
                "media": [
                    {
                        "id": "cc9b04ef-5e1c-4f0d-8bc1-552bbb593808",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "084cbb84-dc41-4b0c-8670-0bde8daab579",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "1ee58a6d-63fc-4739-a7d7-53ae79cc8c5a",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "084cbb84-dc41-4b0c-8670-0bde8daab579",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "212ec704-1fa7-4b51-abc4-602ebb6c6764",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "084cbb84-dc41-4b0c-8670-0bde8daab579",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 2490,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1571
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 919
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-76cf-ab54-119ee095c22b",
            "userName": "alicia",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": [
            {
                "id": "7b383fb0-a1e7-4346-a9e7-18f738381734",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "89a61883-b2d9-426c-997d-8a164be123b7",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "58e657ff-f40c-4117-9d45-ddcc3344d26c",
            "authorId": "019a6208-e158-7c10-b881-5a6138c91177",
            "body": "Amo cuando la vida hace push sin avisar 😩",
            "createdAt": 1759548912996,
            "lastUpdatedAt": 1759556977052
        },
        "reactions": {
            "total": 17795,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9755
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8040
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "58e657ff-f40c-4117-9d45-ddcc3344d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "056cd510-3bf1-4c72-a809-1943c3362ed4",
                    "body": "El descanso es un commit que nunca llega 💤",
                    "createdAt": 1759556239151,
                    "lastUpdatedAt": 1759557684637
                },
                "media": [],
                "reactions": {
                    "total": 10376,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7617
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2759
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "58e657ff-f40c-4117-9d45-ddcc3344d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "ef5997b5-b2ec-4909-8f12-00053908c75c",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759558314231,
                    "lastUpdatedAt": 1759552510579
                },
                "media": [
                    {
                        "id": "ad84d9d6-5f47-463e-98e0-dbfdaf2b9d17",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "ef5997b5-b2ec-4909-8f12-00053908c75c",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "64a1e1fd-d32e-4702-b680-98651c602ffb",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "ef5997b5-b2ec-4909-8f12-00053908c75c",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "f96bf892-ae43-4094-ac5f-2543b60447b2",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                        "parentId": "ef5997b5-b2ec-4909-8f12-00053908c75c",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 17336,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7778
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9558
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "58e657ff-f40c-4117-9d45-ddcc3344d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
                    "userName": "sammy",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "ad943746-74c5-4253-9c81-c8ec3baa4d35",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759553404249,
                    "lastUpdatedAt": 1759552422634
                },
                "media": [],
                "reactions": {
                    "total": 3538,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1219
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2319
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7c10-b881-5a6138c91177",
            "userName": "nate",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "8356e143-1bf9-4cfd-ba7c-af69444b677e",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Mi jefe cree que soy IA, y no se equivoca 😶‍🌫️",
            "createdAt": 1754247017523,
            "lastUpdatedAt": 1754255857463
        },
        "reactions": {
            "total": 17432,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8376
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9056
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "8356e143-1bf9-4cfd-ba7c-af69444b677e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "44c327d7-ea2c-4b71-b528-df78b3064b95",
                    "body": "No tengo expectativas, solo excepciones 💀",
                    "createdAt": 1754254120803,
                    "lastUpdatedAt": 1754251179392
                },
                "media": [
                    {
                        "id": "4d9b6102-4de4-49a7-8fab-2dfb46b0476f",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                        "parentId": "44c327d7-ea2c-4b71-b528-df78b3064b95",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 14321,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5707
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8614
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "8356e143-1bf9-4cfd-ba7c-af69444b677e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
                    "userName": "tommy",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "0036e56b-c76f-4d37-9cdf-b2039e97861e",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1754247421935,
                    "lastUpdatedAt": 1754247388067
                },
                "media": [],
                "reactions": {
                    "total": 3494,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 446
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3048
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "64c324bb-7b7a-4296-8dd4-77023126b1e4",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "8356e143-1bf9-4cfd-ba7c-af69444b677e",
                "parentType": "POST"
            },
            {
                "id": "c0ddab47-c8a7-4495-bb1a-2029a910d369",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "8356e143-1bf9-4cfd-ba7c-af69444b677e",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "0bd05973-6836-4c4f-a591-b842fb7ac6df",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "Soy productivo en teoría y caos en práctica 😬",
            "createdAt": 1751547099711,
            "lastUpdatedAt": 1751551361515
        },
        "reactions": {
            "total": 11365,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 6215
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5150
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "0bd05973-6836-4c4f-a591-b842fb7ac6df",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "70753841-cd10-45bd-accc-1768c4b5ccaf",
                    "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
                    "createdAt": 1751552968482,
                    "lastUpdatedAt": 1751556313255
                },
                "media": [
                    {
                        "id": "201a42af-9244-4ffc-baa2-c8873879fb27",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
                        "parentId": "70753841-cd10-45bd-accc-1768c4b5ccaf",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "33592b82-b0cc-478e-9d7b-766c734889d4",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
                        "parentId": "70753841-cd10-45bd-accc-1768c4b5ccaf",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 9613,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1852
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7761
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "3feaaa33-804c-462f-8a3d-f4a66b112469",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1759575525424,
            "lastUpdatedAt": 1759585254519
        },
        "reactions": {
            "total": 8608,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2388
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6220
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "ec9cb429-e4b2-407b-bc47-8084d0a630f5",
            "authorId": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "body": "El café no me despierta, solo me mantiene triste con energía ☕",
            "createdAt": 1753194773118,
            "lastUpdatedAt": 1753195849741
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [
            {
                "parent": {
                    "id": "ec9cb429-e4b2-407b-bc47-8084d0a630f5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "cdf23c4b-27cf-4547-ae69-8ed37b4a7645",
                    "body": "No estoy triste, solo corriendo garbage collector interno 🧠",
                    "createdAt": 1753198411273,
                    "lastUpdatedAt": 1753204762547
                },
                "media": [],
                "reactions": {
                    "total": 6770,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3076
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3694
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "ec9cb429-e4b2-407b-bc47-8084d0a630f5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
                    "userName": "tommy",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "e876b77e-e53e-4e9c-8297-74e6c2bb814d",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1753204655934,
                    "lastUpdatedAt": 1753201058377
                },
                "media": [],
                "reactions": {
                    "total": 4183,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 358
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3825
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "ec9cb429-e4b2-407b-bc47-8084d0a630f5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-76cf-ab54-119ee095c22b",
                    "userName": "alicia",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "03be4d39-8b99-48f8-8083-7cdb4863c556",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1753203737719,
                    "lastUpdatedAt": 1753199044046
                },
                "media": [],
                "reactions": {
                    "total": 10435,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 648
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9787
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "userName": "marie",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "5b1491f5-b06d-4dcf-b720-2e82424483fc",
            "authorId": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
            "createdAt": 1749203761673,
            "lastUpdatedAt": 1749208409239
        },
        "reactions": {
            "total": 13358,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8181
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5177
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "userName": "carol",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": [
            {
                "id": "380fca0e-0dd5-4ceb-8e13-28793713fabc",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "thumbnailUrl": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "parentId": "5b1491f5-b06d-4dcf-b720-2e82424483fc",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "2746b459-3901-4be0-a133-15beb6b6bb2f",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "Tengo fe, pero sin dependencias 😇",
            "createdAt": 1762814218284,
            "lastUpdatedAt": 1762816775013
        },
        "reactions": {
            "total": 5505,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2370
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3135
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "55d70e38-588b-4e62-8365-0963abad15b4",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "Error 404: Motivación not found 😭",
            "createdAt": 1748751445070,
            "lastUpdatedAt": 1748753382135
        },
        "reactions": {
            "total": 19450,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9913
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9537
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "55d70e38-588b-4e62-8365-0963abad15b4",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
                    "userName": "marie",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "5fe4e75e-37b8-48cc-8498-531147c76c42",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1748759905903,
                    "lastUpdatedAt": 1748757852614
                },
                "media": [],
                "reactions": {
                    "total": 11837,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9948
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1889
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": [
            {
                "id": "7014464f-6712-449e-87eb-85b3183d251d",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "55d70e38-588b-4e62-8365-0963abad15b4",
                "parentType": "POST"
            },
            {
                "id": "a80c5200-4d47-4976-92b4-2221dc6ca306",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "55d70e38-588b-4e62-8365-0963abad15b4",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "9b8f93c1-7ccc-481e-9ce5-6c9decc503a3",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Reiniciando esperanza... fallo al iniciar 💀",
            "createdAt": 1752784309873,
            "lastUpdatedAt": 1752791535155
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "de30c6cd-65ee-4366-9496-163dbfe0fa4a",
            "authorId": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1753331867746,
            "lastUpdatedAt": 1753341770893
        },
        "reactions": {
            "total": 9434,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 6064
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3370
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
            "userName": "carol",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "74c269a0-51e0-4e64-879b-d4799bc7a74e",
            "authorId": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1754815138700,
            "lastUpdatedAt": 1754824784302
        },
        "reactions": {
            "total": 4735,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4597
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 138
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "userName": "sammy",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "9eb7544d-516c-48ec-a4a5-d1fb7a0f6198",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "No todos los bugs son del código, algunos vienen del alma 👾",
            "createdAt": 1760568456690,
            "lastUpdatedAt": 1760577750965
        },
        "reactions": {
            "total": 15868,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 5932
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9936
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "9eb7544d-516c-48ec-a4a5-d1fb7a0f6198",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
                    "userName": "tommy",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "5c994e2d-e89c-463c-b51d-a751c0da28c7",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1760573153365,
                    "lastUpdatedAt": 1760571013262
                },
                "media": [],
                "reactions": {
                    "total": 9592,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5467
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4125
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "c9d2e5eb-8027-460d-93ca-f4169e1fb177",
            "authorId": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1755917136731,
            "lastUpdatedAt": 1755921397369
        },
        "reactions": {
            "total": 7257,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2529
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4728
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "c9d2e5eb-8027-460d-93ca-f4169e1fb177",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "048c3c6c-f02a-43f6-bb31-cc1c3d660de5",
                    "body": "No tengo plan, solo improviso con dignidad 😏",
                    "createdAt": 1755918844212,
                    "lastUpdatedAt": 1755926357192
                },
                "media": [],
                "reactions": {
                    "total": 3303,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1640
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1663
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "userName": "jena",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": [
            {
                "id": "425cf0b5-e738-4330-8671-529ffd3a1c02",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "thumbnailUrl": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "parentId": "c9d2e5eb-8027-460d-93ca-f4169e1fb177",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "191bc125-351a-470a-8967-dc8e0225367e",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "No todos los bugs son del código, algunos vienen del alma 👾",
            "createdAt": 1759718119733,
            "lastUpdatedAt": 1759719490856
        },
        "reactions": {
            "total": 5854,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1233
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4621
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "191bc125-351a-470a-8967-dc8e0225367e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "21977e8f-343d-4883-ab69-d79fadffa31a",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759726926182,
                    "lastUpdatedAt": 1759726640324
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "191bc125-351a-470a-8967-dc8e0225367e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "6669bab6-06b5-4914-a6bb-e44cfd4185b3",
                    "body": "Tengo fe, pero sin dependencias 😇",
                    "createdAt": 1759723541060,
                    "lastUpdatedAt": 1759723424235
                },
                "media": [],
                "reactions": {
                    "total": 6709,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 395
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6314
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": [
            {
                "id": "6411234d-b681-4bfb-a869-14a61d04a182",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "191bc125-351a-470a-8967-dc8e0225367e",
                "parentType": "POST"
            },
            {
                "id": "ac664fd0-4a69-41e7-a8bd-b47f2ed8f3d5",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "191bc125-351a-470a-8967-dc8e0225367e",
                "parentType": "POST"
            },
            {
                "id": "67951016-44b5-4d91-866b-64ff19a03682",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "191bc125-351a-470a-8967-dc8e0225367e",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "f4c56164-f350-4af5-a11a-6e8f5b015fda",
            "authorId": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1757708860569,
            "lastUpdatedAt": 1757710851323
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
            "userName": "val",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "f17fc5bd-d002-44ee-8941-b24f19b2a530",
            "authorId": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1751302001475,
            "lastUpdatedAt": 1751307147321
        },
        "reactions": {
            "total": 13386,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4696
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8690
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "userName": "marie",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "559a3e74-d510-408e-9640-29a460ebb95e",
            "authorId": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1757769422743,
            "lastUpdatedAt": 1757777380100
        },
        "reactions": {
            "total": 13902,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7810
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6092
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "559a3e74-d510-408e-9640-29a460ebb95e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
                    "userName": "dan",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "5142753a-b04d-4ee1-b759-4358bf4b5c42",
                    "body": "No busco amor, busco uptime ❤️‍🔥",
                    "createdAt": 1757775798581,
                    "lastUpdatedAt": 1757770938881
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "559a3e74-d510-408e-9640-29a460ebb95e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "1d934800-c15e-4609-acd9-21023803e2c6",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1757770439258,
                    "lastUpdatedAt": 1757774628998
                },
                "media": [
                    {
                        "id": "5d38392e-5760-4633-96f8-62836b28939b",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "1d934800-c15e-4609-acd9-21023803e2c6",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "63d2d444-f502-4bfc-8e94-e26b7b5ee1bc",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "1d934800-c15e-4609-acd9-21023803e2c6",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "98ef108f-39f4-4bbc-a240-d95ce85b818f",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                        "parentId": "1d934800-c15e-4609-acd9-21023803e2c6",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 16735,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9217
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7518
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "userName": "marie",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "4b59c815-de3a-42c0-8bb4-0d51ace08030",
            "authorId": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
            "createdAt": 1759343874384,
            "lastUpdatedAt": 1759347251803
        },
        "reactions": {
            "total": 7894,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7867
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 27
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "4b59c815-de3a-42c0-8bb4-0d51ace08030",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "5dde6d27-c3ea-42da-a6d3-5a3c093bb380",
                    "body": "Error 404: Motivación not found 😭",
                    "createdAt": 1759349151661,
                    "lastUpdatedAt": 1759353737655
                },
                "media": [],
                "reactions": {
                    "total": 11095,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3111
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7984
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
            "userName": "marie",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "Cada commit emocional tiene rollback incluido 💀",
            "createdAt": 1759628310522,
            "lastUpdatedAt": 1759633406991
        },
        "reactions": {
            "total": 10071,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3708
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6363
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "b7a2c706-7383-4fae-8ba7-a45b6b804c65",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759636969409,
                    "lastUpdatedAt": 1759631213674
                },
                "media": [],
                "reactions": {
                    "total": 8850,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7972
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 878
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "aef52782-84f2-42e9-9fb9-fed24df1c0b7",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759630401734,
                    "lastUpdatedAt": 1759631790147
                },
                "media": [],
                "reactions": {
                    "total": 11026,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4190
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6836
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
                    "userName": "sammy",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "37fbb765-2f6b-4a74-965a-5238e0b90031",
                    "body": "Soy productivo en teoría y caos en práctica 😬",
                    "createdAt": 1759630036930,
                    "lastUpdatedAt": 1759629619286
                },
                "media": [],
                "reactions": {
                    "total": 10924,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9066
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1858
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": [
            {
                "id": "28fd7788-0e3b-42ec-8191-96babebf8db1",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "parentId": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
                "parentType": "POST"
            },
            {
                "id": "9a750228-d346-4521-8de2-db5755a6e442",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "parentId": "1a1616a6-6ce8-486e-b91f-8d65aaa57ac3",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "34858eaf-bd2d-43b7-8dcd-2501ff928b9e",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
            "createdAt": 1761146659626,
            "lastUpdatedAt": 1761155965092
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": []
    },
    {
        "post": {
            "id": "77c736e5-3a7a-4042-a14b-dbda42e33468",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Mi autoestima tiene warnings 😬",
            "createdAt": 1752861738814,
            "lastUpdatedAt": 1752862927421
        },
        "reactions": {
            "total": 3175,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1742
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 1433
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "9b865ae9-4f9f-457f-b689-0cdee0193c84",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Mis sueños están en mantenimiento 💤",
            "createdAt": 1758427813210,
            "lastUpdatedAt": 1758434795695
        },
        "reactions": {
            "total": 10824,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 5386
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5438
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "bb82f1e0-723a-451a-8c8f-143813091541",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1749622643936,
            "lastUpdatedAt": 1749625398600
        },
        "reactions": {
            "total": 4478,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1188
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3290
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "bb82f1e0-723a-451a-8c8f-143813091541",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "bc9c5b74-fb2d-4b92-892f-4252d61a47c9",
                    "body": "Error 404: Motivación not found 😭",
                    "createdAt": 1749623583550,
                    "lastUpdatedAt": 1749628496462
                },
                "media": [],
                "reactions": {
                    "total": 2691,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 590
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2101
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "bb82f1e0-723a-451a-8c8f-143813091541",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "fe096299-c548-4538-b043-8e2aeacd4133",
                    "body": "No soy antisocial, solo uso modo avión 🛫",
                    "createdAt": 1749630677776,
                    "lastUpdatedAt": 1749624435700
                },
                "media": [],
                "reactions": {
                    "total": 194,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 97
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 97
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "bb82f1e0-723a-451a-8c8f-143813091541",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "1a8b4401-b7d3-4e7c-bb17-fb4177354733",
                    "body": "Reiniciando esperanza... fallo al iniciar 💀",
                    "createdAt": 1749629655630,
                    "lastUpdatedAt": 1749631400366
                },
                "media": [],
                "reactions": {
                    "total": 10790,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2023
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8767
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "de54ce17-a3a9-4183-8875-c066ffc22966",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
            "createdAt": 1762576578246,
            "lastUpdatedAt": 1762580402190
        },
        "reactions": {
            "total": 13151,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 6386
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6765
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "de54ce17-a3a9-4183-8875-c066ffc22966",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "f8b2d932-ce7b-46af-b0fa-84bc4de5110c",
                    "body": "Si tu ex fue un error, qué fue tu reintento? 💀",
                    "createdAt": 1762583614244,
                    "lastUpdatedAt": 1762581791425
                },
                "media": [
                    {
                        "id": "841b5d11-8c97-47a5-bee1-1be974eabe27",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                        "parentId": "f8b2d932-ce7b-46af-b0fa-84bc4de5110c",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "a12bf699-88d5-4807-a582-aebf8d12d4db",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                        "parentId": "f8b2d932-ce7b-46af-b0fa-84bc4de5110c",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 14182,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5616
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8566
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "de54ce17-a3a9-4183-8875-c066ffc22966",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "49687307-e49c-4cf3-a0b2-cb5ea3c733f2",
                    "body": "Dios me dio talento, pero el WiFi no ayuda 🙃",
                    "createdAt": 1762577928104,
                    "lastUpdatedAt": 1762584838047
                },
                "media": [],
                "reactions": {
                    "total": 8879,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7179
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1700
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "a84e5e31-16d1-487b-9ce8-683b528ea632",
            "authorId": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
            "createdAt": 1760214166520,
            "lastUpdatedAt": 1760217751397
        },
        "reactions": {
            "total": 13667,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9840
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3827
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "userName": "john",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": []
    },
    {
        "post": {
            "id": "1a9e8664-bc85-4db9-b9d0-16a77ad4c350",
            "authorId": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "body": "No lloro, debuggeo con lágrimas 😭",
            "createdAt": 1756046043619,
            "lastUpdatedAt": 1756048085735
        },
        "reactions": {
            "total": 7749,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7549
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 200
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "1a9e8664-bc85-4db9-b9d0-16a77ad4c350",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "b4907b8a-0d47-422d-be9e-dbd82432852a",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1756047947002,
                    "lastUpdatedAt": 1756051361833
                },
                "media": [],
                "reactions": {
                    "total": 11336,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8823
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2513
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "userName": "tommy",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "9716eda8-d1b9-4f44-afda-e43af8acfca6",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Mis planes se despliegan con más errores que mi backend 😩",
            "createdAt": 1749573560289,
            "lastUpdatedAt": 1749581247612
        },
        "reactions": {
            "total": 13154,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8477
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4677
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "9e8c1cee-572d-4f82-86a9-1ccf3c995980",
            "authorId": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1761019113056,
            "lastUpdatedAt": 1761024366970
        },
        "reactions": {
            "total": 14644,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8956
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5688
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "userName": "ruben",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "c109e2fb-36d4-41bc-bffa-86b58c0c0c73",
            "authorId": "019a6208-e158-7bff-a339-1c92b4823199",
            "body": "Todo fine, como un try sin catch 😭",
            "createdAt": 1762339296281,
            "lastUpdatedAt": 1762340107876
        },
        "reactions": {
            "total": 17511,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8328
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9183
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "c109e2fb-36d4-41bc-bffa-86b58c0c0c73",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "ae39b54e-edee-40b5-984d-a37850acc868",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1762346473578,
                    "lastUpdatedAt": 1762346169011
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "c109e2fb-36d4-41bc-bffa-86b58c0c0c73",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
                    "userName": "alekz",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "768ecee4-0fe8-486f-989a-e0fb448b66bb",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1762348788245,
                    "lastUpdatedAt": 1762348384611
                },
                "media": [
                    {
                        "id": "e337bccd-0140-4811-ac2c-ff0b107ce1d5",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "768ecee4-0fe8-486f-989a-e0fb448b66bb",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 11621,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8143
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3478
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "c109e2fb-36d4-41bc-bffa-86b58c0c0c73",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
                    "userName": "alekz",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "2bdbb34a-3cde-45ef-9251-c1447b81236b",
                    "body": "Mi sarcasmo no necesita documentación 📜",
                    "createdAt": 1762341456233,
                    "lastUpdatedAt": 1762348701289
                },
                "media": [],
                "reactions": {
                    "total": 12534,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2559
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9975
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7bff-a339-1c92b4823199",
            "userName": "luna",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
            "authorId": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "body": "Las metas son como los commits, siempre las reescribo 😭",
            "createdAt": 1753176280991,
            "lastUpdatedAt": 1753182059344
        },
        "reactions": {
            "total": 12928,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3129
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9799
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7310-baa7-2c50a62b5129",
                    "userName": "maggie",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "00912e79-bb53-4d4c-a940-33d32b612518",
                    "body": "Si tu ex fue un error, qué fue tu reintento? 💀",
                    "createdAt": 1753181894831,
                    "lastUpdatedAt": 1753184779562
                },
                "media": [],
                "reactions": {
                    "total": 13805,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8571
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5234
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "b9e2bb6f-053b-4ebb-a9ea-5ea419070d45",
                    "body": "Soy productivo en teoría y caos en práctica 😬",
                    "createdAt": 1753183802158,
                    "lastUpdatedAt": 1753183530964
                },
                "media": [],
                "reactions": {
                    "total": 7041,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1722
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5319
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "41f67a58-be74-48c8-ab85-20cd9e734726",
                    "body": "Me amo, pero con lag ❤️‍🔥",
                    "createdAt": 1753183201996,
                    "lastUpdatedAt": 1753182402308
                },
                "media": [],
                "reactions": {
                    "total": 14210,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6896
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7314
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "userName": "jena",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": [
            {
                "id": "02f11ae4-6bbe-4a76-bafd-c7e65bcc3fd3",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "thumbnailUrl": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "parentId": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                "parentType": "POST"
            },
            {
                "id": "161716e7-fa81-4c28-a06c-b134401b6c2a",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "thumbnailUrl": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "parentId": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                "parentType": "POST"
            },
            {
                "id": "74ea1eeb-4ecb-4b27-947d-9e8905b0fa8f",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "thumbnailUrl": "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
                "parentId": "43ba5d51-8a74-4b0d-a09e-42c9bf1864d1",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "8732819b-309f-4fbc-ba2c-57f57336de29",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1751667499146,
            "lastUpdatedAt": 1751675215781
        },
        "reactions": {
            "total": 8688,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4022
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4666
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": [
            {
                "id": "319d753d-e00a-4cdc-93b0-95b7ea8bb22a",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "parentId": "8732819b-309f-4fbc-ba2c-57f57336de29",
                "parentType": "POST"
            },
            {
                "id": "102827e7-c76d-44ec-8984-899b954da7d1",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "parentId": "8732819b-309f-4fbc-ba2c-57f57336de29",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "c3c72dab-d011-4413-b96e-71f85d1569ce",
            "authorId": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "body": "Soy open source, pero sin soporte 😬",
            "createdAt": 1757123957067,
            "lastUpdatedAt": 1757125569105
        },
        "reactions": {
            "total": 12562,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 5086
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 7476
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "c3c72dab-d011-4413-b96e-71f85d1569ce",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-76cf-ab54-119ee095c22b",
                    "userName": "alicia",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "6d793f40-f42f-4489-b5f0-6b95758517c5",
                    "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
                    "createdAt": 1757132138173,
                    "lastUpdatedAt": 1757126970178
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "c3c72dab-d011-4413-b96e-71f85d1569ce",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "05d50d3c-e271-46a7-a162-ed6b2b9e047c",
                    "body": "La soledad tiene mejor UX que algunas apps 😒",
                    "createdAt": 1757128415769,
                    "lastUpdatedAt": 1757127096374
                },
                "media": [],
                "reactions": {
                    "total": 12871,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3761
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9110
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "userName": "sophia",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "3d973986-6ac8-4c35-b6ce-7593bdcf4dab",
            "authorId": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1753174343025,
            "lastUpdatedAt": 1753181597575
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
            "userName": "sammy",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "7e9838e9-e435-4435-9ad5-b127fadf9025",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                "parentId": "3d973986-6ac8-4c35-b6ce-7593bdcf4dab",
                "parentType": "POST"
            },
            {
                "id": "6791aa6f-383f-4016-a82b-97ab8fc4548e",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                "parentId": "3d973986-6ac8-4c35-b6ce-7593bdcf4dab",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "dac48a14-a2e9-4d80-9e38-3844898b5abb",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Todo fine, como un try sin catch 😭",
            "createdAt": 1751897875762,
            "lastUpdatedAt": 1751902821972
        },
        "reactions": {
            "total": 1441,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1259
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 182
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "dac48a14-a2e9-4d80-9e38-3844898b5abb",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
                    "userName": "ruben",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "f9c9986f-5f21-4508-9bb5-de339ff758ab",
                    "body": "Mis sueños están en mantenimiento 💤",
                    "createdAt": 1751903947792,
                    "lastUpdatedAt": 1751904893960
                },
                "media": [],
                "reactions": {
                    "total": 12478,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4283
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8195
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "dac48a14-a2e9-4d80-9e38-3844898b5abb",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "b868e3df-6cd7-4c4a-97a2-c9fdd7716845",
                    "body": "Soy open source, pero sin soporte 😬",
                    "createdAt": 1751901681191,
                    "lastUpdatedAt": 1751898674065
                },
                "media": [],
                "reactions": {
                    "total": 5341,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1663
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3678
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
            "authorId": "019a6208-e158-7bff-a339-1c92b4823199",
            "body": "Las metas son como los commits, siempre las reescribo 😭",
            "createdAt": 1755697145990,
            "lastUpdatedAt": 1755697467884
        },
        "reactions": {
            "total": 16984,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7100
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9884
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "d586ec24-8d2a-4e7f-bac2-8c0f5cf0e8fd",
                    "body": "Mis sueños están en mantenimiento 💤",
                    "createdAt": 1755697795171,
                    "lastUpdatedAt": 1755704822024
                },
                "media": [],
                "reactions": {
                    "total": 7578,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4930
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2648
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
                    "userName": "dan",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "a47a3470-231f-442c-8c7b-afc9b4384cd2",
                    "body": "No estoy triste, solo corriendo garbage collector interno 🧠",
                    "createdAt": 1755701865640,
                    "lastUpdatedAt": 1755702064845
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "7e3a0dc5-2261-4a8c-85f9-419013b481d3",
                    "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
                    "createdAt": 1755700009372,
                    "lastUpdatedAt": 1755706207928
                },
                "media": [],
                "reactions": {
                    "total": 12893,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3650
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9243
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7bff-a339-1c92b4823199",
            "userName": "luna",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": [
            {
                "id": "8f68cc64-785f-45b2-be5d-d619f2517e1e",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "parentId": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
                "parentType": "POST"
            },
            {
                "id": "2650b0a6-219b-4c99-b200-676619a6adcc",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "thumbnailUrl": "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
                "parentId": "2880b3b7-8e5b-4a71-8712-54887c32d26c",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "93e14a67-3b73-4871-8539-c45e87e3748e",
            "authorId": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "body": "La soledad tiene mejor UX que algunas apps 😒",
            "createdAt": 1748190873905,
            "lastUpdatedAt": 1748194447858
        },
        "reactions": {
            "total": 13540,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4280
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9260
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "userName": "dan",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": [
            {
                "id": "c82f05be-7b81-4b26-be39-8a9fd4d512c3",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "parentId": "93e14a67-3b73-4871-8539-c45e87e3748e",
                "parentType": "POST"
            },
            {
                "id": "c7ffc43b-83c4-4bfc-b922-60de5b48b14e",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "parentId": "93e14a67-3b73-4871-8539-c45e87e3748e",
                "parentType": "POST"
            },
            {
                "id": "2285ee6c-dccf-4f4c-b4c8-e20d6e2a7bbd",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                "parentId": "93e14a67-3b73-4871-8539-c45e87e3748e",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "71abcb8f-6ad0-489e-af05-5d988e427ce0",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
            "createdAt": 1758210099794,
            "lastUpdatedAt": 1758210202326
        },
        "reactions": {
            "total": 9890,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3039
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6851
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "82cd137b-b56e-495d-98c3-87644751da1f",
            "authorId": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "body": "No todos los bugs son del código, algunos vienen del alma 👾",
            "createdAt": 1748304757303,
            "lastUpdatedAt": 1748310468325
        },
        "reactions": {
            "total": 1157,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1050
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 107
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "82cd137b-b56e-495d-98c3-87644751da1f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
                    "userName": "ruben",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "362d7047-582c-4698-83df-6c1eb70d1390",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1748308424075,
                    "lastUpdatedAt": 1748313653742
                },
                "media": [],
                "reactions": {
                    "total": 3966,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1190
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 2776
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "82cd137b-b56e-495d-98c3-87644751da1f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "eebc265b-1f91-4774-aaf5-6709526d4d00",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1748312909634,
                    "lastUpdatedAt": 1748312310598
                },
                "media": [],
                "reactions": {
                    "total": 11042,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7432
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3610
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "82cd137b-b56e-495d-98c3-87644751da1f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
                    "userName": "jena",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "883abd58-1eee-472c-81e5-fb68e8353411",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1748309896180,
                    "lastUpdatedAt": 1748307565842
                },
                "media": [],
                "reactions": {
                    "total": 8697,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 596
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8101
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
            "userName": "sophia",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": [
            {
                "id": "e73bc70e-8481-49ab-92a0-d72e791617db",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "82cd137b-b56e-495d-98c3-87644751da1f",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "dbb4a90e-a600-4c99-97b7-4243de322794",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1756403862428,
            "lastUpdatedAt": 1756407585810
        },
        "reactions": {
            "total": 9591,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 169
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9422
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "dbb4a90e-a600-4c99-97b7-4243de322794",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "77cf85f6-423c-4448-a5e0-0e1c9bf5a185",
                    "body": "Nada como una depresión con WiFi rápido 💀",
                    "createdAt": 1756412892391,
                    "lastUpdatedAt": 1756409512143
                },
                "media": [],
                "reactions": {
                    "total": 17330,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7881
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9449
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "dbb4a90e-a600-4c99-97b7-4243de322794",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
                    "userName": "alekz",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "562be379-2d77-42a2-8e34-90cefc73b778",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1756413301479,
                    "lastUpdatedAt": 1756410549320
                },
                "media": [
                    {
                        "id": "e8f59939-8ce4-4f89-8e1a-955d7bcdc7cd",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "562be379-2d77-42a2-8e34-90cefc73b778",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "3a8ddcd4-5117-4bb0-9b45-ef6a5fe6f9ba",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "562be379-2d77-42a2-8e34-90cefc73b778",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "12115a6d-be01-4cd0-b58c-b21a1675d5c5",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
                        "parentId": "562be379-2d77-42a2-8e34-90cefc73b778",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 9503,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2233
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7270
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "ec5ba198-a307-4246-a208-fe0ecc8060ce",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1758459985390,
            "lastUpdatedAt": 1758467837922
        },
        "reactions": {
            "total": 11719,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7626
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4093
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "ec5ba198-a307-4246-a208-fe0ecc8060ce",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7ff1-a019-55e81e921eaa",
                    "userName": "carol",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "cc23b284-26fe-4cce-ba74-490be2213242",
                    "body": "La inteligencia artificial no arregla estupidez natural 🤖",
                    "createdAt": 1758466241002,
                    "lastUpdatedAt": 1758467396677
                },
                "media": [],
                "reactions": {
                    "total": 15777,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8379
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7398
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "ec5ba198-a307-4246-a208-fe0ecc8060ce",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "edbd863c-87d5-48dc-9a12-5b5ed2a35ab8",
                    "body": "No busco amor, busco uptime ❤️‍🔥",
                    "createdAt": 1758461764213,
                    "lastUpdatedAt": 1758466421905
                },
                "media": [],
                "reactions": {
                    "total": 6227,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2058
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4169
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "42aa3751-16c0-465f-8024-265f1461796f",
            "authorId": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1761111752697,
            "lastUpdatedAt": 1761116629149
        },
        "reactions": {
            "total": 5980,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1434
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4546
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "42aa3751-16c0-465f-8024-265f1461796f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "10d128df-5f45-458f-93ca-e0e814b583ac",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1761121283870,
                    "lastUpdatedAt": 1761113448053
                },
                "media": [],
                "reactions": {
                    "total": 5770,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2594
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3176
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "42aa3751-16c0-465f-8024-265f1461796f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7310-baa7-2c50a62b5129",
                    "userName": "maggie",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "4244a2d4-e552-4618-87ff-b17ea121390c",
                    "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
                    "createdAt": 1761119971322,
                    "lastUpdatedAt": 1761119286863
                },
                "media": [
                    {
                        "id": "6a87a1b7-bab3-4576-bc17-f01fb20d3466",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "parentId": "4244a2d4-e552-4618-87ff-b17ea121390c",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "05a03957-8bee-41f8-a2fb-699b90d9e5ee",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "parentId": "4244a2d4-e552-4618-87ff-b17ea121390c",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "4dcd2ad3-ec4c-4a40-b4a5-6cf5bd12807c",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "parentId": "4244a2d4-e552-4618-87ff-b17ea121390c",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 8715,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7433
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1282
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "42aa3751-16c0-465f-8024-265f1461796f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
                    "userName": "leo",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "924610c1-8183-4577-859c-26acd7aab710",
                    "body": "El bug soy yo 😩",
                    "createdAt": 1761116384994,
                    "lastUpdatedAt": 1761111792593
                },
                "media": [],
                "reactions": {
                    "total": 9814,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8459
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1355
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "userName": "tommy",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "e6b5c3b5-7007-483f-9975-8be71bd31e09",
            "authorId": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "body": "No tengo expectativas, solo excepciones 💀",
            "createdAt": 1748031031296,
            "lastUpdatedAt": 1748038989496
        },
        "reactions": {
            "total": 18899,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9135
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9764
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "userName": "john",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": []
    },
    {
        "post": {
            "id": "999fbbe2-4a9c-4700-9382-7f2482b9ec8f",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Mi productividad depende del humor del universo 🌚",
            "createdAt": 1762223726926,
            "lastUpdatedAt": 1762227009343
        },
        "reactions": {
            "total": 10005,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1740
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8265
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "999fbbe2-4a9c-4700-9382-7f2482b9ec8f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
                    "userName": "jena",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "182883b1-1573-49bc-8222-fbbc777916d5",
                    "body": "Soy productivo en teoría y caos en práctica 😬",
                    "createdAt": 1762228568405,
                    "lastUpdatedAt": 1762225759769
                },
                "media": [],
                "reactions": {
                    "total": 7972,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6205
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1767
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": [
            {
                "id": "54e1eb76-e4d6-4531-9e63-f37b25a16139",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "999fbbe2-4a9c-4700-9382-7f2482b9ec8f",
                "parentType": "POST"
            },
            {
                "id": "16ee5c53-604c-427d-af84-ab546cb03984",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "999fbbe2-4a9c-4700-9382-7f2482b9ec8f",
                "parentType": "POST"
            },
            {
                "id": "95473811-8f86-4d58-9ba0-11f4a5e2eccc",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "999fbbe2-4a9c-4700-9382-7f2482b9ec8f",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "fe2144d2-cb35-46e0-a035-277751188034",
            "authorId": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "body": "No me odio, solo no me haría merge 🤝",
            "createdAt": 1756501658674,
            "lastUpdatedAt": 1756502108950
        },
        "reactions": {
            "total": 6966,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 738
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6228
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "fe2144d2-cb35-46e0-a035-277751188034",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7310-baa7-2c50a62b5129",
                    "userName": "maggie",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "242696cf-aad4-419f-8046-ec21cbd3b99c",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1756507145344,
                    "lastUpdatedAt": 1756510181743
                },
                "media": [],
                "reactions": {
                    "total": 12957,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6000
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6957
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
            "userName": "jena",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "72928bfb-5f9f-44c9-bf53-70df0a0402f5",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Las metas son como los commits, siempre las reescribo 😭",
            "createdAt": 1750825452148,
            "lastUpdatedAt": 1750832136985
        },
        "reactions": {
            "total": 7153,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 6401
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 752
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "72928bfb-5f9f-44c9-bf53-70df0a0402f5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "b2ef264d-6478-4e9b-8149-81a49a841c3a",
                    "body": "El descanso es un commit que nunca llega 💤",
                    "createdAt": 1750826583546,
                    "lastUpdatedAt": 1750831608172
                },
                "media": [],
                "reactions": {
                    "total": 16128,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8936
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7192
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "72928bfb-5f9f-44c9-bf53-70df0a0402f5",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
                    "userName": "dan",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "a45a4ff8-d083-48bc-9075-6e5b845db978",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1750827129789,
                    "lastUpdatedAt": 1750830677967
                },
                "media": [],
                "reactions": {
                    "total": 9525,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1816
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7709
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": [
            {
                "id": "904f64fb-fbc0-4e47-920c-053286e28efe",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                "parentId": "72928bfb-5f9f-44c9-bf53-70df0a0402f5",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "662206b7-0400-448f-90c9-df641eaccf80",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Mis sueños están en mantenimiento 💤",
            "createdAt": 1753913289285,
            "lastUpdatedAt": 1753915831961
        },
        "reactions": {
            "total": 16405,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9308
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 7097
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "42b0c31b-d563-4c1c-bbdc-9dc163ddd4d2",
            "authorId": "019a6208-e158-7bff-a339-1c92b4823199",
            "body": "El descanso es un commit que nunca llega 💤",
            "createdAt": 1750866622150,
            "lastUpdatedAt": 1750866674365
        },
        "reactions": {
            "total": 5935,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3447
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 2488
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "42b0c31b-d563-4c1c-bbdc-9dc163ddd4d2",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
                    "userName": "tommy",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "6441abae-4e5b-4c15-a7dc-06cb045d66a9",
                    "body": "No lloro, debuggeo con lágrimas 😭",
                    "createdAt": 1750870712715,
                    "lastUpdatedAt": 1750872493375
                },
                "media": [],
                "reactions": {
                    "total": 11308,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4115
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7193
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "42b0c31b-d563-4c1c-bbdc-9dc163ddd4d2",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
                    "userName": "marie",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "be8a2312-00cc-41df-8fec-120f90f41e59",
                    "body": "Amo cuando la vida hace push sin avisar 😩",
                    "createdAt": 1750873653911,
                    "lastUpdatedAt": 1750867674726
                },
                "media": [],
                "reactions": {
                    "total": 12273,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4217
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8056
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "42b0c31b-d563-4c1c-bbdc-9dc163ddd4d2",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
                    "userName": "marie",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "1c12ea5e-e6a1-4fc3-88b9-e0d77a7889c3",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1750875085435,
                    "lastUpdatedAt": 1750868107921
                },
                "media": [
                    {
                        "id": "88d029a4-7433-474a-a81c-a0baa93bc03a",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "parentId": "1c12ea5e-e6a1-4fc3-88b9-e0d77a7889c3",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "87e34cf5-ccc7-458c-9c52-e1843047db55",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "parentId": "1c12ea5e-e6a1-4fc3-88b9-e0d77a7889c3",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "c2408b4e-1b7e-4fc5-9bf3-0015155f188e",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                        "parentId": "1c12ea5e-e6a1-4fc3-88b9-e0d77a7889c3",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 7471,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4471
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3000
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7bff-a339-1c92b4823199",
            "userName": "luna",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "856ae6b3-47c7-449d-9f1a-aac72be98965",
            "authorId": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "body": "Mis emociones están en beta 🚧",
            "createdAt": 1753893649025,
            "lastUpdatedAt": 1753893682849
        },
        "reactions": {
            "total": 12926,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7243
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5683
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "856ae6b3-47c7-449d-9f1a-aac72be98965",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7111-8a7a-9a44f3de887b",
                    "userName": "sophia",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "5a627c1c-f61c-462a-bbed-1283495dd956",
                    "body": "Soy productivo en teoría y caos en práctica 😬",
                    "createdAt": 1753898947790,
                    "lastUpdatedAt": 1753895352827
                },
                "media": [
                    {
                        "id": "b90a4df8-5690-49f1-9e15-c208a174c96c",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
                        "parentId": "5a627c1c-f61c-462a-bbed-1283495dd956",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 13728,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9905
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3823
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "856ae6b3-47c7-449d-9f1a-aac72be98965",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
                    "userName": "ruben",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "077b870f-f1e6-4167-8a9a-698e9121a67a",
                    "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
                    "createdAt": 1753899869218,
                    "lastUpdatedAt": 1753895354206
                },
                "media": [
                    {
                        "id": "d8648e02-7c7b-4c25-8493-7b3c6fa9836f",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
                        "parentId": "077b870f-f1e6-4167-8a9a-698e9121a67a",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 9945,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1299
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8646
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
            "userName": "dan",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "de8a30cb-3eb3-4e5c-ba30-3096e9a91ecb",
            "authorId": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "body": "Mis planes se despliegan con más errores que mi backend 😩",
            "createdAt": 1758851042735,
            "lastUpdatedAt": 1758851608910
        },
        "reactions": {
            "total": 9633,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8686
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 947
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "userName": "tommy",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "b0d85af9-f3d5-444c-ab3c-f8ecee17abf4",
            "authorId": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1748365063278,
            "lastUpdatedAt": 1748372534133
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "userName": "leo",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": [
            {
                "id": "f8a97cef-7d06-4fed-a391-f834e491989f",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "thumbnailUrl": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "parentId": "b0d85af9-f3d5-444c-ab3c-f8ecee17abf4",
                "parentType": "POST"
            },
            {
                "id": "348a6bf3-34d7-439d-9aa5-ca451a7da868",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "thumbnailUrl": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "parentId": "b0d85af9-f3d5-444c-ab3c-f8ecee17abf4",
                "parentType": "POST"
            },
            {
                "id": "cd1fa295-5e63-4467-adcd-df65c691d876",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "thumbnailUrl": "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
                "parentId": "b0d85af9-f3d5-444c-ab3c-f8ecee17abf4",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "e42e90cc-33ad-4fe7-ba62-71aaec49315d",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
            "createdAt": 1760555631923,
            "lastUpdatedAt": 1760562689854
        },
        "reactions": {
            "total": 5803,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3326
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 2477
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "e42e90cc-33ad-4fe7-ba62-71aaec49315d",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
                    "userName": "jayleen",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "75433f17-3afc-46e4-9d7d-c9c6364a2359",
                    "body": "La inteligencia artificial no arregla estupidez natural 🤖",
                    "createdAt": 1760558286199,
                    "lastUpdatedAt": 1760555671932
                },
                "media": [
                    {
                        "id": "95e6f8c0-5e60-4e06-ba11-a676e65bcf45",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "75433f17-3afc-46e4-9d7d-c9c6364a2359",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "68d1330a-b01a-48b3-a110-93132bbffd7f",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "75433f17-3afc-46e4-9d7d-c9c6364a2359",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "222fecfe-4c81-4e71-b3ee-3e9da0402857",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                        "parentId": "75433f17-3afc-46e4-9d7d-c9c6364a2359",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 7277,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3788
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 3489
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "180f4d04-ebbc-403d-a600-ccd0beee633e",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
            "createdAt": 1759329711700,
            "lastUpdatedAt": 1759333508701
        },
        "reactions": {
            "total": 13739,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9162
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4577
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "180f4d04-ebbc-403d-a600-ccd0beee633e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "d3c2298a-17ca-4af8-810f-2c14543b0798",
                    "body": "Si tu ex fue un error, qué fue tu reintento? 💀",
                    "createdAt": 1759337476669,
                    "lastUpdatedAt": 1759337298950
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "180f4d04-ebbc-403d-a600-ccd0beee633e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7b4b-b882-ae63b59c793d",
                    "userName": "jena",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "f9f9d69d-17cb-40c6-8b05-f3a766fe1c1c",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1759334903168,
                    "lastUpdatedAt": 1759335986581
                },
                "media": [],
                "reactions": {
                    "total": 12528,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 4342
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8186
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": [
            {
                "id": "214c3f67-5852-46ae-8747-8111310dda7c",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "180f4d04-ebbc-403d-a600-ccd0beee633e",
                "parentType": "POST"
            },
            {
                "id": "78168044-cc62-401b-988c-aac75281352b",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "180f4d04-ebbc-403d-a600-ccd0beee633e",
                "parentType": "POST"
            },
            {
                "id": "2201c097-ddec-40c5-b25e-4c3509a3d62c",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
                "parentId": "180f4d04-ebbc-403d-a600-ccd0beee633e",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "52675c3c-e57a-4ea5-bc98-87e56540e698",
            "authorId": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "body": "Mi productividad depende del humor del universo 🌚",
            "createdAt": 1759660642138,
            "lastUpdatedAt": 1759662746175
        },
        "reactions": {
            "total": 11469,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7655
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3814
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "52675c3c-e57a-4ea5-bc98-87e56540e698",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "8404483b-0e53-44ff-9032-f62542c96e94",
                    "body": "No estoy triste, solo corriendo garbage collector interno 🧠",
                    "createdAt": 1759664381688,
                    "lastUpdatedAt": 1759668689021
                },
                "media": [],
                "reactions": {
                    "total": 2337,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1797
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 540
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "userName": "leo",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "5d025ea8-8ad5-41a0-9e40-09828b7a6f46",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
            "createdAt": 1759424373790,
            "lastUpdatedAt": 1759426209854
        },
        "reactions": {
            "total": 13947,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7998
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5949
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "9adaca50-21aa-4e28-8e3f-ec0042f2766a",
            "authorId": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1757695710788,
            "lastUpdatedAt": 1757705003786
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
            "userName": "john",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": []
    },
    {
        "post": {
            "id": "281f431d-8526-40df-bd37-32a6c3964d07",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Mis emociones están en beta 🚧",
            "createdAt": 1749287469220,
            "lastUpdatedAt": 1749290771258
        },
        "reactions": {
            "total": 11806,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3437
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8369
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "9da459fb-af8e-4706-98fe-c4796500a0dd",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "Soy open source, pero sin soporte 😬",
            "createdAt": 1754286339217,
            "lastUpdatedAt": 1754293297462
        },
        "reactions": {
            "total": 10282,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3648
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6634
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "9da459fb-af8e-4706-98fe-c4796500a0dd",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7af9-b2ce-f0a45247b1cb",
                    "userName": "sammy",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "ec3c7eee-3173-4a6a-81bc-1864f80cde10",
                    "body": "Mi autoestima tiene warnings 😬",
                    "createdAt": 1754293510357,
                    "lastUpdatedAt": 1754295788425
                },
                "media": [],
                "reactions": {
                    "total": 16066,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9890
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6176
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "9da459fb-af8e-4706-98fe-c4796500a0dd",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "4ad7e047-41b9-4a55-b83a-dfa4d2948aa6",
                    "body": "No todos los héroes llevan capa, algunos solo sufren en silencio 😪",
                    "createdAt": 1754294419838,
                    "lastUpdatedAt": 1754294186537
                },
                "media": [],
                "reactions": {
                    "total": 8413,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7183
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1230
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "9da459fb-af8e-4706-98fe-c4796500a0dd",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
                    "userName": "jayleen",
                    "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
                },
                "comment": {
                    "id": "a3a9e8a1-f1a8-40c1-b14b-0b45ef87dc23",
                    "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
                    "createdAt": 1754293679293,
                    "lastUpdatedAt": 1754287027398
                },
                "media": [],
                "reactions": {
                    "total": 10774,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5908
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4866
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "d80d7be2-14a8-4eb4-ac37-649492e1fb7e",
            "authorId": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "body": "El WiFi es más estable que tus relaciones 😭",
            "createdAt": 1750092109605,
            "lastUpdatedAt": 1750101180557
        },
        "reactions": {
            "total": 16459,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8050
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8409
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "d80d7be2-14a8-4eb4-ac37-649492e1fb7e",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "785d928b-617a-440f-8364-3fadd78e00a9",
                    "body": "Dormir es para los que no tienen ansiedad y remordimientos 😴",
                    "createdAt": 1750093855217,
                    "lastUpdatedAt": 1750093001474
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "userName": "tommy",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "4ca58d78-0cd1-4255-b93a-50f773ce68a4",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "No estoy triste, solo corriendo garbage collector interno 🧠",
            "createdAt": 1749092093679,
            "lastUpdatedAt": 1749092749519
        },
        "reactions": {
            "total": 13683,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7038
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 6645
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": [
            {
                "id": "b589e17e-6e43-4e3a-b515-f34c03318b70",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
                "parentId": "4ca58d78-0cd1-4255-b93a-50f773ce68a4",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "e057c725-053c-436b-9e28-84ed6cc648ea",
            "authorId": "019a6208-e158-7310-baa7-2c50a62b5129",
            "body": "Soy productivo en teoría y caos en práctica 😬",
            "createdAt": 1758338473842,
            "lastUpdatedAt": 1758346252290
        },
        "reactions": {
            "total": 8228,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7248
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 980
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7310-baa7-2c50a62b5129",
            "userName": "maggie",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": []
    },
    {
        "post": {
            "id": "a5b3708e-0135-471d-9b5d-350167bb4bc7",
            "authorId": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "body": "No lloro, debuggeo con lágrimas 😭",
            "createdAt": 1758889154481,
            "lastUpdatedAt": 1758897400315
        },
        "reactions": {
            "total": 8266,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4395
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3871
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "a5b3708e-0135-471d-9b5d-350167bb4bc7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-78db-b431-4a1aa0cfce00",
                    "userName": "john",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "f59d745f-2a13-4af7-83d9-b548f9396a09",
                    "body": "Nada como una depresión con WiFi rápido 💀",
                    "createdAt": 1758894539895,
                    "lastUpdatedAt": 1758894833921
                },
                "media": [],
                "reactions": {
                    "total": 11161,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1518
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9643
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "a5b3708e-0135-471d-9b5d-350167bb4bc7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7624-ac54-48efe7c39c89",
                    "userName": "maurice",
                    "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
                },
                "comment": {
                    "id": "a1d527a2-62c4-43d1-8f95-ae8bee789bca",
                    "body": "El café no me despierta, solo me mantiene triste con energía ☕",
                    "createdAt": 1758890781340,
                    "lastUpdatedAt": 1758898870072
                },
                "media": [],
                "reactions": {
                    "total": 14789,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5916
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8873
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "a5b3708e-0135-471d-9b5d-350167bb4bc7",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
                    "userName": "leo",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "57b1df20-2c62-4e17-9207-1fbdb29ad9b2",
                    "body": "No busco amor, busco uptime ❤️‍🔥",
                    "createdAt": 1758892660193,
                    "lastUpdatedAt": 1758898240663
                },
                "media": [],
                "reactions": {
                    "total": 14894,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8261
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 6633
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-70a1-8b9d-3a5ac51eaa12",
            "userName": "tommy",
            "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
        },
        "media": []
    },
    {
        "post": {
            "id": "2fa359f4-d02f-45e0-9b3a-54e58a79fc6f",
            "authorId": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "body": "El WiFi es más estable que tus relaciones 😭",
            "createdAt": 1758229959410,
            "lastUpdatedAt": 1758233377895
        },
        "reactions": {
            "total": 10066,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 996
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 9070
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-708a-bdec-9f72b5bb16ef",
            "userName": "jayleen",
            "avatarUrl": "https://images.unsplash.com/photo-1650357935585-66f914bcc4b9"
        },
        "media": [
            {
                "id": "dc8e7378-c10e-454a-8259-37197c0cab38",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "2fa359f4-d02f-45e0-9b3a-54e58a79fc6f",
                "parentType": "POST"
            },
            {
                "id": "328c0e5b-6f10-4254-831b-bc7d80726fec",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "2fa359f4-d02f-45e0-9b3a-54e58a79fc6f",
                "parentType": "POST"
            },
            {
                "id": "c63da85e-4cdb-4697-b9c7-60147070e78d",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "thumbnailUrl": "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02",
                "parentId": "2fa359f4-d02f-45e0-9b3a-54e58a79fc6f",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "070b1192-51d7-4016-b3db-62acd407612f",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Si el silencio hablara, me bloquearía también 😬",
            "createdAt": 1753855145883,
            "lastUpdatedAt": 1753857441597
        },
        "reactions": {
            "total": 5607,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 328
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5279
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "adac48b1-818c-48ec-82d7-28d2dcb7fc14",
            "authorId": "019a6208-e158-76cf-ab54-119ee095c22b",
            "body": "Mis sueños están en mantenimiento 💤",
            "createdAt": 1756251099342,
            "lastUpdatedAt": 1756256549047
        },
        "reactions": {
            "total": 12961,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 4310
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 8651
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-76cf-ab54-119ee095c22b",
            "userName": "alicia",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "601d2e64-9ab4-4b43-be74-a902f6043780",
            "authorId": "019a6208-e158-799c-bcc1-9305b2210de0",
            "body": "El descanso es un commit que nunca llega 💤",
            "createdAt": 1752134768687,
            "lastUpdatedAt": 1752141153508
        },
        "reactions": {
            "total": 12045,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 8574
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3471
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "601d2e64-9ab4-4b43-be74-a902f6043780",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "dcca3492-7a8f-4777-81ae-ec67d1b38698",
                    "body": "Me encanta cómo la gente confunde opinión con conocimiento 💀",
                    "createdAt": 1752140461074,
                    "lastUpdatedAt": 1752140773925
                },
                "media": [],
                "reactions": {
                    "total": 10618,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 1977
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 8641
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "601d2e64-9ab4-4b43-be74-a902f6043780",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
                    "userName": "marie",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "3fccbd71-c668-4d06-9f65-9bf0d264f61c",
                    "body": "Los lunes deberían venir con botón de deshacer 💤",
                    "createdAt": 1752143944904,
                    "lastUpdatedAt": 1752136310054
                },
                "media": [],
                "reactions": {
                    "total": 9383,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8863
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 520
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "601d2e64-9ab4-4b43-be74-a902f6043780",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
                    "userName": "ruben",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "113e6ac5-0cc4-4947-b95e-015af3beae73",
                    "body": "Error 404: Motivación not found 😭",
                    "createdAt": 1752143182198,
                    "lastUpdatedAt": 1752138721098
                },
                "media": [
                    {
                        "id": "6086fdda-439c-42dd-a5c4-a7337e89591d",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "parentId": "113e6ac5-0cc4-4947-b95e-015af3beae73",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "20f3017e-1ee8-4f47-911b-5b601cc2def4",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
                        "parentId": "113e6ac5-0cc4-4947-b95e-015af3beae73",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 8966,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 3248
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5718
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-799c-bcc1-9305b2210de0",
            "userName": "andres",
            "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
        },
        "media": [
            {
                "id": "57fe6fe0-3770-44df-aed7-7c587e0350eb",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "601d2e64-9ab4-4b43-be74-a902f6043780",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "d86dd607-fc53-4f90-8138-a0b8e1bf1f7f",
            "authorId": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "body": "Amo cuando la vida hace push sin avisar 😩",
            "createdAt": 1749841718749,
            "lastUpdatedAt": 1749843660815
        },
        "reactions": {
            "total": 12367,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9142
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 3225
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "d86dd607-fc53-4f90-8138-a0b8e1bf1f7f",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
                    "userName": "ruben",
                    "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
                },
                "comment": {
                    "id": "cc5dbacb-7520-483e-9470-24de1b51fde4",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1749843472953,
                    "lastUpdatedAt": 1749844686744
                },
                "media": [],
                "reactions": {
                    "total": 6903,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2119
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 4784
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "userName": "ruben",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "0e31615d-0267-4cba-91a7-b770cfe5887a",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "No soy antisocial, solo uso modo avión 🛫",
            "createdAt": 1750138321825,
            "lastUpdatedAt": 1750144342654
        },
        "reactions": {
            "total": 6352,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 1880
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4472
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "0e31615d-0267-4cba-91a7-b770cfe5887a",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7bff-a339-1c92b4823199",
                    "userName": "luna",
                    "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
                },
                "comment": {
                    "id": "d2bd162e-dad8-44bc-b1d1-08ef4f7fb80f",
                    "body": "Mi mente es un for loop infinito 🧠",
                    "createdAt": 1750139501423,
                    "lastUpdatedAt": 1750145350948
                },
                "media": [
                    {
                        "id": "8bc3dc2f-9d99-4526-833c-86f3620c7eaf",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                        "parentId": "d2bd162e-dad8-44bc-b1d1-08ef4f7fb80f",
                        "parentType": "COMMENT"
                    },
                    {
                        "id": "4365ed0b-b2d9-4f97-93be-98cda38c4d4d",
                        "type": "IMAGE",
                        "url": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                        "thumbnailUrl": "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
                        "parentId": "d2bd162e-dad8-44bc-b1d1-08ef4f7fb80f",
                        "parentType": "COMMENT"
                    }
                ],
                "reactions": {
                    "total": 9896,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 9391
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 505
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "0e31615d-0267-4cba-91a7-b770cfe5887a",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
                    "userName": "claire",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "3abb1d31-950d-440b-8be3-4cc566c1b5d7",
                    "body": "Sarcasmo nivel: Documentación de código perfecta 😏",
                    "createdAt": 1750146309955,
                    "lastUpdatedAt": 1750147743463
                },
                "media": [],
                "reactions": {
                    "total": 17449,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 7761
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9688
                        }
                    ],
                    "root": "COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": [
            {
                "id": "4b6716bd-fbb0-4ef7-9dcb-cb1a0446f8fa",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "0e31615d-0267-4cba-91a7-b770cfe5887a",
                "parentType": "POST"
            },
            {
                "id": "d7ad5b38-2f5c-4745-8b68-1652a6f2123c",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "thumbnailUrl": "https://images.unsplash.com/photo-1551218808-94e220e084d2",
                "parentId": "0e31615d-0267-4cba-91a7-b770cfe5887a",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "3d2c1ab2-8778-4f7f-be15-d9f9ab4d1b84",
            "authorId": "019a6208-e158-7c10-b881-5a6138c91177",
            "body": "No todos los héroes llevan capa, algunos solo sufren en silencio 😪",
            "createdAt": 1751854679633,
            "lastUpdatedAt": 1751863533751
        },
        "reactions": {
            "total": 11572,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7389
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4183
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7c10-b881-5a6138c91177",
            "userName": "nate",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    },
    {
        "post": {
            "id": "019476d2-6aa7-4aba-b910-43a7bec06a0a",
            "authorId": "019a6208-e158-7624-ac54-48efe7c39c89",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1755996212178,
            "lastUpdatedAt": 1755997840122
        },
        "reactions": {
            "total": 7453,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3153
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4300
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7624-ac54-48efe7c39c89",
            "userName": "maurice",
            "avatarUrl": "https://images.unsplash.com/photo-1634399240802-5a319e85fb2f"
        },
        "media": []
    },
    {
        "post": {
            "id": "774778c7-44c0-4196-bc17-730d8849d81c",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1748358043945,
            "lastUpdatedAt": 1748365731405
        },
        "reactions": {
            "total": 6444,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 2025
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 4419
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": [
            {
                "id": "67a95e95-bb47-4d14-bfb4-c7bb533cca72",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                "parentId": "774778c7-44c0-4196-bc17-730d8849d81c",
                "parentType": "POST"
            },
            {
                "id": "1a8f93d3-9bd1-4c40-b585-694c00dd9d0b",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                "thumbnailUrl": "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
                "parentId": "774778c7-44c0-4196-bc17-730d8849d81c",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "ce9bebba-17d0-42d5-89fc-ab1d7416b8ea",
            "authorId": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "body": "Mis sueños están en mantenimiento 💤",
            "createdAt": 1753694104447,
            "lastUpdatedAt": 1753699405083
        },
        "reactions": {
            "total": 1088,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 412
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 676
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "ce9bebba-17d0-42d5-89fc-ab1d7416b8ea",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7c10-b881-5a6138c91177",
                    "userName": "nate",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "e14c9998-bfde-4f07-a494-ca1103be8edb",
                    "body": "No todos los héroes llevan capa, algunos solo sufren en silencio 😪",
                    "createdAt": 1753701700641,
                    "lastUpdatedAt": 1753703894250
                },
                "media": [],
                "reactions": {
                    "total": 18093,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 8891
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 9202
                        }
                    ],
                    "root": "COOL"
                }
            },
            {
                "parent": {
                    "id": "ce9bebba-17d0-42d5-89fc-ab1d7416b8ea",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7df2-8300-0a332b9f97f0",
                    "userName": "val",
                    "avatarUrl": "https://images.unsplash.com/photo-1633783714421-332b7f929148"
                },
                "comment": {
                    "id": "0d14d9e2-3f9f-4386-8e15-de91e72ba926",
                    "body": "No lloro, debuggeo con lágrimas 😭",
                    "createdAt": 1753696858643,
                    "lastUpdatedAt": 1753700121685
                },
                "media": [],
                "reactions": {
                    "total": 6802,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 5025
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 1777
                        }
                    ],
                    "root": "NOT_COOL"
                }
            },
            {
                "parent": {
                    "id": "ce9bebba-17d0-42d5-89fc-ab1d7416b8ea",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7eb9-8297-b1013b7f4cd9",
                    "userName": "dan",
                    "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
                },
                "comment": {
                    "id": "7a74caee-0d5e-4966-bce1-3a3497ef8106",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1753703428179,
                    "lastUpdatedAt": 1753696582348
                },
                "media": [],
                "reactions": {
                    "total": 11894,
                    "highest": "COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 6514
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 5380
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-74aa-84a1-fb4934cb115f",
            "userName": "claire",
            "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
        },
        "media": []
    },
    {
        "post": {
            "id": "696fec42-97b9-4c6c-b738-1e27c14c10ae",
            "authorId": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
            "createdAt": 1749958978532,
            "lastUpdatedAt": 1749966375885
        },
        "reactions": {
            "total": 12155,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 9745
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 2410
                }
            ],
            "root": "NOT_COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7db3-b98c-aaa9a7d19cc1",
            "userName": "ruben",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": []
    },
    {
        "post": {
            "id": "92e46d7f-b9d2-4ebe-ba09-21362e72acca",
            "authorId": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "body": "No tengo plan, solo improviso con dignidad 😏",
            "createdAt": 1750460438101,
            "lastUpdatedAt": 1750465062853
        },
        "reactions": {
            "total": 8400,
            "highest": "COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 7784
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 616
                }
            ],
            "root": "COOL"
        },
        "comments": [
            {
                "parent": {
                    "id": "92e46d7f-b9d2-4ebe-ba09-21362e72acca",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-799c-bcc1-9305b2210de0",
                    "userName": "andres",
                    "avatarUrl": "https://images.unsplash.com/photo-1633567212208-7888836d8868"
                },
                "comment": {
                    "id": "5fe9422e-052d-421e-82dd-153860a24d24",
                    "body": "Lorem ipsum dolor sit amet, consectetur adipiscing elit.\nSed non risus. Suspendisse lectus tortor, dignissim sit amet, adipiscing nec, ultricies sed, dolor.\nCras elementum ultrices diam. Maecenas ligula massa, varius a, semper congue, euismod non, mi.\nProin porttitor, orci nec nonummy molestie, enim est eleifend mi, non fermentum diam nisl sit amet erat.\nDuis semper. Duis arcu massa, scelerisque vitae, consequat in, pretium a, enim.\nPellentesque congue. Ut in risus volutpat libero pharetra tempor. Cras vestibulum bibendum augue.\nPraesent egestas leo in pede. Praesent blandit odio eu enim. Pellentesque sed dui ut augue blandit sodales.\nVestibulum ante ipsum primis in faucibus orci luctus et ultrices posuere cubilia Curae;\nAliquam nibh. Mauris ac mauris sed pede pellentesque fermentum. Maecenas adipiscing ante non diam sodales hendrerit.\nUt velit mauris, egestas sed, gravida nec, ornare ut, mi. Aenean ut orci vel massa suscipit pulvinar.\nNulla sollicitudin. Fusce varius, ligula non tempus aliquam, nunc turpis ullamcorper nibh, in tempus sapien eros vitae ligula.\nPellentesque rhoncus nunc et augue. Integer id felis. Curabitur aliquet pellentesque diam.\nInteger quis metus vitae elit lobortis egestas. Lorem ipsum dolor sit amet, consectetuer adipiscing elit.\nMorbi vel erat non mauris convallis vehicula. Nulla et sapien. Integer tortor tellus, aliquam faucibus, convallis id, congue eu, quam.\nMauris ullamcorper felis vitae erat. Proin feugiat, augue non elementum posuere, metus purus iaculis lectus, et tristique ligula justo vitae magna.\nAliquam convallis sollicitudin purus. Praesent aliquam, enim at fermentum mollis, ligula massa adipiscing nisl, ac euismod nibh nisl eu lectus.\nFusce vulputate sem at sapien. Vivamus leo. Aliquam euismod libero eu enim.\nNullam nec magna. Duis dignissim, eros quis lobortis dictum, ante odio laoreet felis, non posuere lectus arcu non nisl.\nAliquam erat volutpat. Maecenas convallis. Sed eu sapien nec sapien placerat placerat.\nAliquam dapibus diam at turpis tincidunt feugiat. Nullam ac erat. In fringilla, justo vel dignissim dapibus, eros libero viverra sapien, et pulvinar orci leo a leo.\nDonec fermentum. Pellentesque malesuada nulla a mi. Duis sapien sem, aliquet nec, commodo eget, consequat quis, neque.\nAliquam faucibus, elit ut dictum aliquet, felis nisl adipiscing sapien, sed malesuada diam lacus eget erat.\nCras mollis scelerisque nunc. Nullam arcu. Aliquam consequat.\nCurabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi. Aenean magna nisl, mollis quis, molestie eu, feugiat in, orci.\nIn hac habitasse platea dictumst. Fusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat. Vestibulum commodo felis quis tortor.\nUt aliquam sollicitudin leo. Cras iaculis ultricies nulla. Donec quis dui at dolor tempor interdum.\nVivamus malesuada ornare est. Etiam tempor. Ut ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci. In hac habitasse platea dictumst.\nFusce convallis, mauris imperdiet gravida bibendum, nisl turpis suscipit mauris, sed placerat ipsum urna sed risus.\nFusce pellentesque suscipit nibh. Integer vitae libero ac risus egestas placerat.\nVestibulum commodo felis quis tortor. Ut aliquam sollicitudin leo. Cras iaculis ultricies nulla.\nDonec quis dui at dolor tempor interdum. Vivamus malesuada ornare est. Etiam tempor.\nUt ullamcorper, ligula eu tempor congue, eros est euismod turpis, id tincidunt sapien risus a quam.\nMaecenas fermentum consequat mi. Donec fermentum. Pellentesque malesuada nulla a mi.\nDuis sapien sem, aliquet nec, commodo eget, consequat quis, neque. Aliquam faucibus elit ut dictum aliquet.\nFelis nisl adipiscing sapien, sed malesuada diam lacus eget erat. Cras mollis scelerisque nunc.\nNullam arcu. Aliquam consequat. Curabitur augue lorem, dapibus quis, laoreet et, pretium ac, nisi.\nAenean magna nisl, mollis quis, molestie eu, feugiat in, orci.",
                    "createdAt": 1750469821717,
                    "lastUpdatedAt": 1750468277484
                },
                "media": [],
                "reactions": {
                    "total": 0,
                    "highest": null,
                    "counts": [],
                    "root": null
                }
            },
            {
                "parent": {
                    "id": "92e46d7f-b9d2-4ebe-ba09-21362e72acca",
                    "type": "POST"
                },
                "author": {
                    "id": "019a6208-e158-7603-a52a-3bacaa7a245e",
                    "userName": "marie",
                    "avatarUrl": "https://images.unsplash.com/photo-1680860673529-b65ba30ae232"
                },
                "comment": {
                    "id": "d6d1a69a-b604-460e-be89-1be497147ecb",
                    "body": "El bug más difícil de arreglar es uno mismo 🪞",
                    "createdAt": 1750463395616,
                    "lastUpdatedAt": 1750463611958
                },
                "media": [],
                "reactions": {
                    "total": 9672,
                    "highest": "NOT_COOL",
                    "counts": [
                        {
                            "reaction": "COOL",
                            "count": 2164
                        },
                        {
                            "reaction": "NOT_COOL",
                            "count": 7508
                        }
                    ],
                    "root": "NOT_COOL"
                }
            }
        ],
        "author": {
            "id": "019a6208-e158-7858-a3df-e361f9ab7b4a",
            "userName": "alekz",
            "avatarUrl": "https://images.unsplash.com/photo-1611001440551-e2e835b003e2"
        },
        "media": [
            {
                "id": "f016c3cc-70f5-4957-bd04-a3e7a8907ae1",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "92e46d7f-b9d2-4ebe-ba09-21362e72acca",
                "parentType": "POST"
            },
            {
                "id": "930cf183-3f8d-47f9-ae26-bf9b4e087646",
                "type": "IMAGE",
                "url": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "thumbnailUrl": "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
                "parentId": "92e46d7f-b9d2-4ebe-ba09-21362e72acca",
                "parentType": "POST"
            }
        ]
    },
    {
        "post": {
            "id": "61fb7e8d-4371-4c12-bfe4-0a07efb90034",
            "authorId": "019a6208-e158-7bff-a339-1c92b4823199",
            "body": "Mi sarcasmo no necesita documentación 📜",
            "createdAt": 1761156271549,
            "lastUpdatedAt": 1761161198170
        },
        "reactions": {
            "total": 0,
            "highest": null,
            "counts": [],
            "root": null
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7bff-a339-1c92b4823199",
            "userName": "luna",
            "avatarUrl": "https://images.unsplash.com/photo-1753775298240-9f734661cd2e"
        },
        "media": []
    },
    {
        "post": {
            "id": "8ce48ccf-c8b6-4cfd-9d4b-47ad84bdf63a",
            "authorId": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "body": "El café no me despierta, solo me mantiene triste con energía ☕",
            "createdAt": 1761158229976,
            "lastUpdatedAt": 1761161640617
        },
        "reactions": {
            "total": 9756,
            "highest": "NOT_COOL",
            "counts": [
                {
                    "reaction": "COOL",
                    "count": 3884
                },
                {
                    "reaction": "NOT_COOL",
                    "count": 5872
                }
            ],
            "root": "COOL"
        },
        "comments": [],
        "author": {
            "id": "019a6208-e158-7d4b-a40e-90c2c51afeb1",
            "userName": "leo",
            "avatarUrl": "https://images.unsplash.com/photo-1681383152363-c470f17c680c"
        },
        "media": []
    }
]""".trimIndent()