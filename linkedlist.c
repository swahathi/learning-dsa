#include<stdlib.h>
#include<stdio.h>
#define MALLOC(p,s)\
    if(!((p)=malloc(s))){\
    fprintf(stderr,"INSUFFICIENT MEMORY");\
    exit(EXIT_FAILURE);\
}\
typedef struct listNode *listPointer;
struct listNode{
    int data;
    listPointer link;
};

void addToList(listPointer *first, listPointer x);//added at the first hence first changes
listPointer getNode(int i,listPointer first);
void insertNode(listPointer *first,listPointer x,listPointer node);
void printList(listPointer first);
void deleteNode(listPointer *first,listPointer trail,listPointer x);

void addToList(listPointer *first,listPointer x){//end of list connection
    listPointer temp;//pointer created
    MALLOC(temp,sizepof(*temp));//temp becomes node
    temp->link=NULL;//temp does not have any connection
    temp->data=value;
    listPointer ptr= *first;//ptrs points to the first node
    if(*first){//!=NULL hence list not empty
        for(;ptr->link;ptr=ptr->link);//loops until condition ptr->link=NULL
        ptr->link=temp;}//connects node 
    else{
        *first=temp;//empty then pointer points to first and created node
    }  
    }
    void printList(listPointer first){//no change since its just printing
        printf("The list contains: ");
        for(;first;first=first->link)
            printf("%4d",first->data);
            printf("/n");
    }
    listPointer getNode(int i,listPointer first){
        listPointer ptr=first;
        for(int x=0;x<i;x++){
            ptr=ptr->link;
        }
        return ptr;}


    void insertNode(listPointer *first,listPointer x,int value){
    
        listPointer temp;
        MALLOC(temp,sizeof(*temp));
        temp->data=value;
        if(*first){
            temp->link=x->link;//another node can exist in between
            x->link=temp
        }
        else{
            temp->link=NULL;
            *first=temp;
        }}
    void deleteNode(listPointer *first,listPointer trail,listPointer x){//deleting x
        if(trail){//trail not alone
            trail->link=x->link;
        }
        else{//is alone
            *first=(*first)->link;
        }
        free(x);
    }

    int main(){
        listPointer head=NULL;
        addtoList(&head,10);
        addToList(&head,20);
        addToList(&head,30);

        printf("List after adding:\n");
        printfList(head);

        insertNode(&head,head,15);
        printList(head);
        return 0;


    }

