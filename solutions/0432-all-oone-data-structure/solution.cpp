class AllOne {
    struct Node {
        int cnt;
        unordered_set<string> keys;
        Node *prev, *next;
        Node(int c) : cnt(c), prev(nullptr), next(nullptr) {}
    };
    Node *head, *tail;
    unordered_map<string, Node*> mp;

    void add(Node *p, Node *x) {
        x->next = p->next;
        x->prev = p;
        p->next->prev = x;
        p->next = x;
    }

    void del(Node *x) {
        x->prev->next = x->next;
        x->next->prev = x->prev;
        delete x;
    }

public:
    AllOne() {
        head = new Node(0);
        tail = new Node(0);
        head->next = tail;
        tail->prev = head;
    }

    void inc(string key) {
        if (!mp.count(key)) {
            if (head->next != tail && head->next->cnt == 1)
                head->next->keys.insert(key), mp[key] = head->next;
            else {
                Node *x = new Node(1);
                x->keys.insert(key);
                add(head, x);
                mp[key] = x;
            }
        } else {
            Node *cur = mp[key], *nxt = cur->next;
            if (nxt != tail && nxt->cnt == cur->cnt + 1)
                nxt->keys.insert(key), mp[key] = nxt;
            else {
                Node *x = new Node(cur->cnt + 1);
                x->keys.insert(key);
                add(cur, x);
                mp[key] = x;
            }
            cur->keys.erase(key);
            if (cur->keys.empty()) del(cur);
        }
    }

    void dec(string key) {
        Node *cur = mp[key];
        if (cur->cnt == 1) mp.erase(key);
        else {
            Node *pre = cur->prev;
            if (pre != head && pre->cnt == cur->cnt - 1)
                pre->keys.insert(key), mp[key] = pre;
            else {
                Node *x = new Node(cur->cnt - 1);
                x->keys.insert(key);
                add(pre, x);
                mp[key] = x;
            }
        }
        cur->keys.erase(key);
        if (cur->keys.empty()) del(cur);
    }

    string getMaxKey() {
        return tail->prev == head ? "" : *tail->prev->keys.begin();
    }

    string getMinKey() {
        return head->next == tail ? "" : *head->next->keys.begin();
    }
};
