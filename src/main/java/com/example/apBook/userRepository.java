package com.example.apBook;

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String title;

@Column(length = 5000)
private String content;

@ManyToOne
private User author;

